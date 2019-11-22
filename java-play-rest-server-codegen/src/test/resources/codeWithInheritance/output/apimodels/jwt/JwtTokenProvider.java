package  jwt;

import exceptions.LCDPException;
import io.jsonwebtoken.*;
import models.Client;
import org.slf4j.LoggerFactory;
import play.api.libs.Crypto;
import plugins.JWTPlugin;

import java.security.PrivateKey;
import java.util.*;

/**
 *
 */
public class JwtTokenProvider {

    static final org.slf4j.Logger LOG = LoggerFactory.getLogger(JwtTokenProvider.class);

    private final int expirationDelay;
    private PrivateKey keyPrivate;


    /**
     *
     */
    public JwtTokenProvider() {
        keyPrivate = JWTPlugin.getPrivateKeyRSA();
        expirationDelay = JWTPlugin.getExpirationDelay();
    }

    /**
     *
     * @param login
     * @param password
     * @return
     * @throws LCDPException
     */
    public String createToken(String login, String password) throws LCDPException {
        final Client client = Client.authenticate(login, Crypto.sign(password));
        if(client == null)
            throw new LCDPException("Client not found, unable to generate token");

        String clientRole = client.getRole().getMachineName().name();

        Map<String,Object> claims = new HashMap<>();

        List<String> roles = new ArrayList<>();
        roles.add(clientRole);
        claims.put("roles",  roles);
        claims.put("id", Long.toString(client.getId()));
        claims.put("iat", new Date());
        claims.put("exp", new Date(System.currentTimeMillis() + expirationDelay));

        LOG.info(String.format( "Create token for client %d (role: %s)",  client.getId(), clientRole));

        return Jwts.builder()
                .setClaims(claims)
                .signWith(keyPrivate, SignatureAlgorithm.RS256)
                .compact();
    }
}
