package org.openapitools.api.security.jwt;

/**
 * Constantes pour l'application
 */
public final class SecurityConstants {
    private SecurityConstants() {}

    public static final String TOKEN_HEADER = "Authorization";
    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String RSA_ENV_NAME = "LCDP_RSA_PUBLIC_KEY";
}