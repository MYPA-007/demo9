package com.myntra;

import io.restassured.RestAssured;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

@Testcontainers
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ProductServiceApplicationTests {

    // Use explicit DockerImageName for MySQL 8.4.6
    @Container
    static MySQLContainer<?> mysqlC = new MySQLContainer<>(DockerImageName.parse("mysql:8.4.6"))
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
        String ProductRequest = """
        {
            "name": "iphone19",
            "price": 10000,
            "description": "best selling mobiles in the world"
        }
        """;

        RestAssured.given()
                .contentType("application/json")
                .body(ProductRequest)
                .when()
                .post("/api/product/create")
                .then()
                .statusCode(201)
                .body("id", Matchers.notNullValue())
                .body("name", Matchers.equalTo("iphone19"))
                .body("price", Matchers.equalTo(10000))
                .body("description", Matchers.equalTo("best selling mobiles in the world"));
    }
}
