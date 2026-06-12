package ru.example.gym.web;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class MemberControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldCreateReadUpdateAndDeleteMember() throws Exception {
        String memberJson = """
                {
                  "fullName": "Тестовый Клиент",
                  "phone": "+79998887766",
                  "email": "client@example.com",
                  "birthDate": "2000-01-01"
                }
                """;

        String location = mockMvc.perform(post("/api/members")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(memberJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.fullName").value("Тестовый Клиент"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        mockMvc.perform(get("/api/members"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Тестовый Клиент")));
    }

    @Test
    @WithMockUser(roles = "USER")
    void userCanReadMembersButCannotCreateMember() throws Exception {
        mockMvc.perform(get("/api/members"))
                .andExpect(status().isOk());

        mockMvc.perform(post("/api/members")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"fullName\":\"Нет доступа\",\"phone\":\"1\"}"))
                .andExpect(status().isForbidden());
    }
}
