package org.openapitools.api.security.jwt;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.SignatureException;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.List;


@Component
public class JwtTokenProvider {

    private static final Logger log = LoggerFactory.getLogger(JwtTokenProvider.class);

    private PublicKey rsaPublicKey;

    /**
     * Constructeur permettant d'initialiser la valeur de la clé RSA publique
     *
     * @throws NoSuchAlgorithmException Algorithme non disponible
     * @throws InvalidKeySpecException Impossible de générer la clé publique
     */
    @Autowired
    public JwtTokenProvider(@Value("${jwt.rsaPublicKey}") String rsaPublicKeyString) throws NoSuchAlgorithmException, InvalidKeySpecException {
        KeyFactory kf = KeyFactory.getInstance("RSA");
        X509EncodedKeySpec keySpecX509 = new X509EncodedKeySpec(Base64.getDecoder().decode(rsaPublicKeyString));
        rsaPublicKey = kf.generatePublic(keySpecX509);
    }

    /**
     * Authentifie l'utilisateur via le token JWT (doit contenir l'ID du client ainsi que ses rôles associés)
     *
     * @param token Token JWT
     * @return Représente l'authentification du client
     */
    public Authentication getAuthentication(String token) {
        Claims claims = getClaimsFromtoken(token);
        String clientId = (String) claims.get("id");
        String role = (String) claims.get("role");
        List<SimpleGrantedAuthority> grantedAuthorities = new ArrayList<>(Collections.singleton(new SimpleGrantedAuthority("ROLE_" + role)));
        Object capabilities = claims.get("capabilities");
        if (ObjectUtils.isNotEmpty(capabilities)) {
            List<String> capabilitiesList = (List<String>) capabilities;
            if (CollectionUtils.isNotEmpty(capabilitiesList)) {
                grantedAuthorities.addAll(capabilitiesList.stream().map(SimpleGrantedAuthority::new).toList());
            }
        }
        UserDetails userDetails = new User(clientId, "", grantedAuthorities);
        return new JsonWebTokenAuthentication(userDetails, token);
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
                .setSigningKey(rsaPublicKey)
                .parseClaimsJws(token);
        return jws.getBody();
    }
}