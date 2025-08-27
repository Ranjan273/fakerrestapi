package org.framework.tests.user;

import org.framework.api.endpoints.UserApi;
import org.framework.base.BaseTest;
import org.framework.models.request.UserRequest;
import org.framework.models.response.UserResponse;
import io.restassured.response.Response;
import org.framework.models.response.UserResponseList;
import org.framework.utils.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class UserTests extends BaseTest {

    Logger logger = new Logger();

    @Test
    public void testCreateUser() {
        // Create request POJO
        //UserRequest userRequest = new UserRequest("John Doe", "Software Engineer");

        // Make the API call using the API Endpoint Manager
        //Response response = UserApi.createUser(userRequest);

        // Validate status code
        //response.then().statusCode(201);

        // Deserialize the response to the POJO
        //UserResponse userResponse = response.as(UserResponse.class);

        // Assertions on the POJO properties
        //Assert.assertNotNull(userResponse.getId(), "User ID should not be null");
        //Assert.assertNotNull(userResponse.getCreatedAt(), "CreatedAt date should not be null");
    }

    @Test
    public void testGetActivities() {

        logger.info("Fetching the list of users from the API");
        Response response = UserApi.getUser();
        response.then().statusCode(200).log().all();
        List<UserResponseList> userResponse = response.jsonPath().getList("data", UserResponseList.class);
        logger.info("Total users fetched: " + userResponse.size());
        for (UserResponseList user : userResponse) {
            if (user != null) {
                Assert.assertNotNull(user.getId(), "User ID should not be null for any user.");
            }

        }
    }
}
