package context;

import io.restassured.response.Response;

public class TestContext {

    private static String objectId;
    private static Response response;

    public static void setObjectId(String id) {
        objectId = id;
    }

    public static String getObjectId() {
        return objectId;
    }

    public static void setResponse(Response res) {
        response = res;
    }

    public static Response getResponse() {
        return response;
    }
}