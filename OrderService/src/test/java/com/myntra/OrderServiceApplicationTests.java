package com.myntra;

import io.restassured.RestAssured;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.cloud.contract.wiremock.AutoConfigureWireMock;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

import static org.hamcrest.MatcherAssert.assertThat;
@Testcontainers
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWireMock(port = 0)
class OrderServiceApplicationTests {

    // Use a valid MySQL 8.0 image
    @Container
    static MySQLContainer<?> mysqlC = new MySQLContainer<>(DockerImageName.parse("mysql:8"))
            .withUsername("root")
            .withPassword("password")
            .withDatabaseName("myDB");

    @DynamicPropertySource
    static void overrideProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", mysqlC::getJdbcUrl);
        registry.add("spring.datasource.username", mysqlC::getUsername);
        registry.add("spring.datasource.password", mysqlC::getPassword);
    }

    @LocalServerPort
    private Integer port;

    @BeforeEach
    public void setup() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = port;
    }

    @Test
    void contextLoads() {
        String request = """
                {
                  "skuCode": "iphone15",
                  "price": 17777,
                  "quantity": 23
                }
                """;

        var response = RestAssured.given()
                .contentType("application/json")
                .body(request)
                .when()
                .post("/api/order")
                .then()
                .statusCode(202)
                .extract()
                .body()
                .asString();

        assertThat(response, Matchers.is("successfully order placed"));
    }
}
