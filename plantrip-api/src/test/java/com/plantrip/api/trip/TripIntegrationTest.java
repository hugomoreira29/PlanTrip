package com.plantrip.api.trip;

import com.jayway.jsonpath.JsonPath;
import com.plantrip.api.TestcontainersConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
public class TripIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void tripsRequireToken() throws Exception {
        mockMvc.perform(get("/api/trips"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void registerReturnsCreated() throws Exception{
        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"email":"ana@test.com","password":"Porto2026"}
                                """))
                .andExpect(status().isCreated());
    }

    private String registerAndLogin(String email) throws Exception{
        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"email":"%s","password":"Porto2026"}
                                """.formatted(email)))
                .andExpect(status().isCreated());

        MvcResult result = mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"email":"%s","password":"Porto2026"}
                                """.formatted(email)))
                .andExpect(status().isOk())
                .andReturn();
        String body = result.getResponse().getContentAsString();
        return JsonPath.read(body, "$.token");
    }

    @Test
    void otherUserCannotSeeTrip() throws Exception{
        String ownerToken = registerAndLogin("owner@test.com");
        MvcResult created = mockMvc.perform(post("/api/trips")
                .contentType(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer " + ownerToken)
                        .content("""
                                {"name":"Lisboa","destination":"Lisboa","startDate":"2027-05-01","endDate":"2027-05-03"}
                                """))
                .andExpect(status().isCreated())
                .andReturn();
        Integer tripId = JsonPath.read(created.getResponse().getContentAsString(), "$.id");

        String strangerToken = registerAndLogin("stranger@test.com");
        mockMvc.perform(get("/api/trips/"+tripId)
        .contentType(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer " + strangerToken))
                .andExpect(status().isNotFound());

    }
}
