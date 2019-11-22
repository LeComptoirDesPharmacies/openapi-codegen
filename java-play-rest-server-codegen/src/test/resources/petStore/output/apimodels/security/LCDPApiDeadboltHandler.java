package  security;

import be.objectify.deadbolt.core.models.Subject;
import be.objectify.deadbolt.java.DeadboltHandler;
import helpers.SecurityHelper;
import helpers.SessionKeys;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.SignatureException;
import jwt.BearerTokenExtractor;
import jwt.JwtTokenVerifier;
import models.Client;
import play.libs.F;
import play.mvc.Http;
import play.mvc.Result;
import play.mvc.Results;

/**
 *
 */
public class LCDPApiDeadboltHandler extends Results implements DeadboltHandler {

    @Override
    public F.Promise<Result> beforeAuthCheck(Http.Context context) {
        String token = BearerTokenExtractor.extractHeaderToken(context.request());
        if(token == null)
            return F.Promise.pure(null);
        JwtTokenVerifier jwtTokenVerifier = new JwtTokenVerifier();
        try{
            Claims claims = jwtTokenVerifier.verifyToken(token);
            Long clientId = Long.parseLong((String) claims.get("id"));
            final Client client = Client.find.byId(clientId);
            if(client == null || !client.isEnabled()) {
                SecurityHelper.clearSession(context);
                return F.Promise.promise(() -> Results.unauthorized());
            }
            SecurityHelper.setAuthenticated(client.getEmail());
            return F.Promise.promise(() -> null);
        }catch (ExpiredJwtException expiredJwt){
            return F.Promise.promise(() -> Results.forbidden(expiredJwt.getMessage()));
        }catch (UnsupportedJwtException unsupportedJwt){
            return F.Promise.promise(() -> Results.badRequest(unsupportedJwt.getMessage()));
        }catch (MalformedJwtException malformedJwt){
            return F.Promise.promise(() -> Results.badRequest(malformedJwt.getMessage()));
        }catch (SignatureException signatureJwt){
            return F.Promise.promise(() -> Results.badRequest(signatureJwt.getMessage()));
        }catch (IllegalArgumentException illegalArgumentJwt){
            return F.Promise.promise(() -> Results.badRequest(illegalArgumentJwt.getMessage()));
        }
    }

    @Override
    public F.Promise<Result> onAuthFailure(Http.Context context, String content) {
        return F.Promise.promise(() -> unauthorized("Insufficient role"));
    }

    @Override
    public Subject getSubject(Http.Context context) {
        return Client.findByEmail(context.session().get(SessionKeys.EMAIL.getLabel()));
    }

    @Override
    public be.objectify.deadbolt.java.DynamicResourceHandler getDynamicResourceHandler(Http.Context context) {
        return null;
    }
}
