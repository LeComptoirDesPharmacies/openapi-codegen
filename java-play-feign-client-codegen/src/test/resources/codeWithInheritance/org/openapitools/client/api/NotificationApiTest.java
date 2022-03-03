package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.model.NotificationSending;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for NotificationApi
 */
public class NotificationApiTest {

    private NotificationApi api;

    @Before
    public void setup() {
        api = new ApiClient().buildClient(NotificationApi.class);
    }

    
    /**
     * Request all notifications
     *
     * 
     */
    @Test
    public void getNotificationsTest() {
        String authorization = null;
        Long number = null;
        Long page = null;
        // List<NotificationSending> response = api.getNotifications(authorization, number, page);

        // TODO: test validations
    }

    /**
     * Request all notifications
     *
     * 
     *
     * This tests the overload of the method that uses a Map for query parameters instead of
     * listing them out individually.
     */
    @Test
    public void getNotificationsTestQueryMap() {
        String authorization = null;
        NotificationApi.GetNotificationsQueryParams queryParams = new NotificationApi.GetNotificationsQueryParams()
            .number(null)
            .page(null);
        // List<NotificationSending> response = api.getNotifications(authorization, queryParams);

    // TODO: test validations
    }
    
}
