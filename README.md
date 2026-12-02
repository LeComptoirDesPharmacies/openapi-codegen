# LCDP open api codegen

## Présentation

Permet de générer le code des clients et des serveurs avec les yaml fournis dans 
le dépôt [lcdp-api](https://bitbucket.org/lecomptoirdespharmacies/lcdp-api)

## Versions

| Module | openapi-generator | Cible Java du jar |
| --- | --- | --- |
| `spring-cloud-feign-client-codegen` | 7.26.0 | 21 |
| `spring-cloud-rest-server-codegen` | 7.26.0 | 21 |
| `react-rest-client-codegen` | 7.26.0 | 21 |
| `python-rest-client-codegen` | 7.26.0 | 11 |
| `java-play-feign-client-codegen` | 7.26.0 | 8 |
| `java-play-rest-server-codegen` | 7.26.0 | 8 |
| `python-fastapi-rest-server-codegen` | 7.26.0 | 8 |
| `python-flask-rest-server-codegen` | 5.3.1 | 8 |

La cible Java d'un module ne peut pas dépasser le runtime Java du consommateur qui
**exécute** son jar — d'où des cibles différentes d'un module à l'autre :

Seul `python-flask-rest-server-codegen` reste en arrière : son bump demande un chantier à
part, les templates amont ayant été renommés entre-temps (`security_controller_` ->
`security_controller`), ce qui ferait perdre silencieusement la surcharge de sécurité LCDP.

- les modules `spring-cloud-*` sont déclarés en dépendance de
  l'`openapi-generator-maven-plugin` : le JDK est celui du build Maven du service. Les services
  qui les consomment (pharmaide, catalog, servant, preference) sont en Java 25, mais la cible
  reste 21 : un jar 21 se charge sur un JDK 25, l'inverse est faux, et 21 garde la marge.
  Attention : **le plugin embarque le cœur openapi-generator**, sa version doit donc être
  alignée sur la colonne ci-dessus, sinon les options du cœur manquent à l'exécution ;
- `react-rest-client-codegen` est lancé par `node-openapi-generator-cli`, avec le JRE de
  l'image npm du front ;
- `python-rest-client-codegen` est lancé en `java -cp` par les services Python, dont les
  images embarquent un **JRE 21** (`openjdk-21-jre`).

L'option `splitOperationsByContentType` est une option du cœur depuis la 7.25.0 : elle se
passe en `globalProperties` (`--global-property`) et non en `configOptions`. Les générateurs
LCDP acceptent encore l'ancienne graphie, pour ne pas rendre muettes les configurations
existantes. Depuis la 7.26.0, le cœur restreint lui-même `produces`/`consumes` de chaque
variante à son media type (#24949) : le client Feign envoie le bon `Accept` sans correctif
maison.

##

# TO DO :

- [] Main documentation
- [] Links to sub README files
