package fr.lcdp.rest.utils;

public class Utils {

    // transform classname (eg: FavoriteProductsApi) to endpoint (eg: /api/v1/favorite-products)
    public static String getEndpoint(String basePath, String className) {
        // Remove "Api" suffix if present
        String classNameTransformed = className.substring(0, className.length() - 3);

        StringBuilder endpoint = new StringBuilder(basePath);
        endpoint.append('/');

        // Convert CamelCase to kebab-case
        for (int i = 0; i < classNameTransformed.length(); i++) {
            char c = classNameTransformed.charAt(i);
            if (Character.isUpperCase(c)) {
                // Add hyphen before uppercase letters (except for the first character)
                if (i > 0) {
                    endpoint.append('-');
                }
                // Convert to lowercase
                endpoint.append(Character.toLowerCase(c));
            } else {
                endpoint.append(c);
            }
        }

        endpoint.append("/**");

        System.out.println("Endpoint: " + endpoint);

        return endpoint.toString();
    }
}
