package org.openapitools.api.security.jwt;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.SignatureException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import java.net.URISyntaxException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;


@Component
public class JwtTokenProvider {

    private static final Logger log = LoggerFactory.getLogger(JwtTokenProvider.class);

    private PublicKey publicKeyRSA;

    /**
     * Constructeur permettant d'initialiser la valeur de la clé RSA publique
     *
     * @throws NoSuchAlgorithmException Algorithme non disponible
     * @throws InvalidKeySpecException Impossible de générer la clé publique
     */
    public JwtTokenProvider() throws NoSuchAlgorithmException, InvalidKeySpecException {
        String secretKey = System.getenv(SecurityConstants.RSA_ENV_NAME);
        KeyFactory kf = KeyFactory.getInstance("RSA");
        X509EncodedKeySpec keySpecX509 = new X509EncodedKeySpec(Base64.getDecoder().decode(secretKey));
        publicKeyRSA = kf.generatePublic(keySpecX509);
    }

    /**
     * Authentifie l'utilisateur via le token JWT (doit contenir l'ID du client ainsi que ses rôles associés)
     *
     * @param token Token JWT
     * @return Représente l'authentification du client
     */
    public Authentication getAuthentication(String token) {
        Claims claims = getClaimsFromtoken(token);
        String clientId = (String)claims.get("id");
        List<String> roles = (List)claims.get("roles");
        Collection<GrantedAuthority> grantedAuthorities = roles
                    .stream()
                    .map(authority -> new SimpleGrantedAuthority("ROLE_"+authority))
                    .collect(Collectors.toList());
        UserDetails userDetails = new User(clientId, "", grantedAuthorities);
        return new UsernamePasswordAuthenticationToken(userDetails, "", userDetails.getAuthorities());
    }

    /**
     * Extraire le token JWT du header
     *
     * @param request Requête HTTP
     * @return Token JWT
     */
    public String resolveToken(HttpServletRequest request) {
        String header = request.getHeader(SecurityConstants.TOKEN_HEADER);
        return header == null ? null : header.replace(SecurityConstants.TOKEN_PREFIX, "");
    }

    /**
     * Validation du token
     *
     * @param token Token JWT
     * @return true si valide, false sinon
     */
    public boolean validateToken(String token) {
        try {
            return getClaimsFromtoken(token) != null;
        }catch (ExpiredJwtException | UnsupportedJwtException | MalformedJwtException | SignatureException | IllegalArgumentException e){
            log.error(String.format("Validate token exception: %s", e.getMessage()));
            return false;
        }
    }

    /**
     * Renvoie les claims pour un token
     *
     * @param token Token JWT
     * @return Liste des claims
     */
    public Claims getClaimsFromtoken(String token) throws ExpiredJwtException, UnsupportedJwtException, MalformedJwtException, SignatureException, IllegalArgumentException {
        Jws<Claims> jws = Jwts.parser()
                .setSigningKey(publicKeyRSA)
                .parseClaimsJws(token);
        return jws.getBody();
    }

    /**
     * Permet d'obtenir un nouveau token depuis le serveur
     *
     * @param serviceUrl URL vers le serveur générateur de token, exemple: http://localhost:9000/auth/api/v1/session
     * @param credential Credential pour s'authentifier auprès du serveur
     * @return Token JWT
     * @throws URISyntaxException Erreur dans l'Url du serveur
     */
    public String getTokenFromServer(String serviceUrl, Credential credential) throws URISyntaxException {
        RestRequest request = new RestRequest();
        ResponseEntity<String> result = request.sendRequest(serviceUrl, credential, HttpMethod.POST, String.class, null);
        return result.getBody();
    }
}