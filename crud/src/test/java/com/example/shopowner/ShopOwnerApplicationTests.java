package com.example.shopowner;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Basic smoke test to confirm that the Spring application context
 * loads successfully. This does NOT require a running database
 * connection to compile; however, running it does require PostgreSQL
 * to be up (since the context wires the datasource).
 */
@SpringBootTest
class ShopOwnerApplicationTests {

    @Test
    void contextLoads() {
        // If the application context fails to load, this test will fail.
    }

}
