package  jwt;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.SignatureException;
import plugins.JWTPlugin;

import java.security.PublicKey;

/**
 *
 */
public class JwtTokenVerifier {

    private PublicKey keyPublic;

    /**
     *
     */
    public JwtTokenVerifier() {
        keyPublic = JWTPlugin.getPublicKeyRSA();
    }

    /**
     * Verify token validity and return payload (claims)
     *
     * @param token Token to verify
     * @return Payload (claims)
     *
     * @throws ExpiredJwtException Exception indicating that a JWT was accepted after it expired and must be rejected.
     * @throws UnsupportedJwtException Exception thrown when receiving a JWT in a particular format/configuration that does not match the format expected by the application.
     * @throws MalformedJwtException Exception indicating that a JWT was not correctly constructed and should be rejected.
     * @throws SignatureException Exception indicating that a signature algorithm is unsupported
     * @throws IllegalArgumentException Thrown to indicate that a method has been passed an illegal or inappropriate argument.
     */
    public Claims verifyToken(String token) throws ExpiredJwtException, UnsupportedJwtException, MalformedJwtException, SignatureException, IllegalArgumentException{
        Jws<Claims> jws = Jwts.parser()
                .setSigningKey(keyPublic)
                .parseClaimsJws(token);
        return jws.getBody();
    }
}
