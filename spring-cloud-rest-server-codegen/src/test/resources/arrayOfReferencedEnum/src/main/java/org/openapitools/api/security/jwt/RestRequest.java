package org.openapitools.api.security.jwt;

import org.springframework.http.*;
import org.springframework.lang.Nullable;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.net.URISyntaxException;

/**
 * Classe permettant de lancer des requêtes HTTP (GET, POST, PUT, DELETE, ...) vers un service, avec un token JWT en entête
 */
public class RestRequest {

    private RestTemplate restTemplate;


    public RestRequest() {
        restTemplate = new RestTemplate();
    }

    /**
     * Méthode générique permettant l'envoie d'une requête vers un service avec un token JWT dans l'entête HTTP
     *
     * @param url URL à atteindre, exemple: http://localhost:9000/auth/api/v1/session/logout
     * @param request Objet à envoyer
     * @param httpMethod Méthode Http, exemple HttpMethod.DELETE, HttpMethod.GET, ...
     * @param responseType Classe de réponse, exemple: String.class
     * @param jwtToken Token JWT
     * @param <T> Réponse de la requête
     *
     * @return Objet de la réponse <T>
     * @throws URISyntaxException Exception si l'URL est mal formée
     */
    public <T> ResponseEntity<T> sendRequest(String url, @Nullable Object request, HttpMethod httpMethod, Class<T> responseType, @Nullable String jwtToken) throws URISyntaxException {
        HttpHeaders headers = new HttpHeaders();
        if(jwtToken != null)
            headers.add(SecurityConstants.TOKEN_HEADER, SecurityConstants.TOKEN_PREFIX + jwtToken);
        RequestEntity requestEntity = new RequestEntity(request, headers, httpMethod, new URI(url));
        return restTemplate.exchange(requestEntity,  responseType);
    }
}