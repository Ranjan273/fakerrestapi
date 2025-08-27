package org.framework.base;

import org.framework.config.ConfigManager;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    @BeforeSuite
    public void setupSuite() {
        ConfigManager.loadProperties();
    }

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = ConfigManager.getProperty("baseUrl");
    }
}

