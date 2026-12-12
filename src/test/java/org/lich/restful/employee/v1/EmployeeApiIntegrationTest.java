package org.lich.restful.employee.v1;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class EmployeeApiIntegrationTest {
    @Autowired MockMvc mvc;

    @Test
    void createThenReadEmployee() throws Exception {
        mvc.perform(post("/api/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"name":"Asha","email":"asha@example.com"}
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").exists())
            .andExpect(jsonPath("$.name").value("Asha"));

        mvc.perform(get("/api/employees"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].email").value("asha@example.com"));
    }

    @Test
    void missingEmployee_returns404() throws Exception {
        mvc.perform(get("/api/employees/9999"))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.message").value("Employee not found: 9999"));
    }

/*    @Test
    void actuatorPrometheusEndpoint_isAvailable() throws Exception {
        mvc.perform(get("/actuator/prometheus"))
                .andExpect(status().isOk())
                .andExpect(content().string(
                        org.hamcrest.Matchers.containsString(
                                "jvm_memory_used_bytes"
                        )
                ));
    }*/
}
