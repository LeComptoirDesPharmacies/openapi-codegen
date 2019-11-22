package  jwt;

import play.mvc.Http;

/**
 *
 */
public class BearerTokenExtractor {

    public static final  String BEARER_TYPE = "bearer";

	private BearerTokenExtractor() {
	}

	/**
	 * Extract the JWT bearer token from a header.
	 *
	 * @param request The request.
	 * @return The token, or null if no JWT authorization header was supplied.
	 */
	public static String extractHeaderToken(Http.Request request) {
		String header = request.getHeader("authorization");
        if (header != null && (header.toLowerCase().startsWith(BEARER_TYPE)))
            return header.substring(BEARER_TYPE.length()).trim();
		return null;
	}
}
