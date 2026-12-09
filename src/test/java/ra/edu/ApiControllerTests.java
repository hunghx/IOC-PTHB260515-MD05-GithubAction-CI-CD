package ra.edu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;

class ApiControllerTests {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = standaloneSetup(new ApiController(new BmiService())).build();
    }

    @Test
    void bmiEndpointShouldReturnCalculation() throws Exception {
        mockMvc.perform(get("/api/bmi")
                        .param("weight", "68")
                        .param("height", "170"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.bmi").value(23.5))
                .andExpect(jsonPath("$.category").value("Bình thường"));
    }

    @Test
    void bmiEndpointShouldRejectInvalidWeight() throws Exception {
        mockMvc.perform(get("/api/bmi")
                        .param("weight", "0")
                        .param("height", "170"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void bmiEndpointShouldRequireParameters() throws Exception {
        mockMvc.perform(get("/api/bmi"))
                .andExpect(status().isBadRequest());
    }
}
