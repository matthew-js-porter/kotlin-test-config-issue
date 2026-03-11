package com.example.kotlin_test_config_issue

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.context.TestConfiguration
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@SpringBootTest
@AutoConfigureMockMvc
class OneTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Test
    fun `invoke test endpoint`() {
        mockMvc.get("/test").andExpect { status { isOk() } }
    }

    @TestConfiguration
    class TestConfig {
        @RestController
        class TestController {
            @GetMapping("/test")
            fun test() = 2
        }
    }

}