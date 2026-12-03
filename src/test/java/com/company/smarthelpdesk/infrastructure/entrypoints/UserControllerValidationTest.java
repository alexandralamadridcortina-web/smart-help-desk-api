package com.company.smarthelpdesk.infrastructure.entrypoints;
import com.company.smarthelpdesk.application.usecase.CreateUserUseCase;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
class UserControllerValidationTest {
    private MockMvc createMockMvc(CreateUserUseCase useCase) {
        LocalValidatorFactoryBean validator =
                new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();
        return MockMvcBuilders
                .standaloneSetup(new UserController(useCase))
                .setControllerAdvice(new GlobalExceptionHandler())
                .setValidator(validator)
                .build();
    }
    @Test
    void shouldRejectInvalidEmailAndEmptyName() throws Exception {
        CreateUserUseCase useCase = mock(CreateUserUseCase.class);
        MockMvc mockMvc = createMockMvc(useCase);
        String json = """
               {
                 "fullName": "",
                 "email": "correo-invalido"
               }
               """;
        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fields.fullName").exists())
                .andExpect(jsonPath("$.fields.email").exists());
        verifyNoInteractions(useCase);
    }
    @Test
    void shouldRejectShortName() throws Exception {
        CreateUserUseCase useCase = mock(CreateUserUseCase.class);
        MockMvc mockMvc = createMockMvc(useCase);
        String json = """
               {
                 "fullName": "Al",
                 "email": "al@example.com"
               }
               """;
        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fields.fullName").exists());
        verifyNoInteractions(useCase);
    }
    @Test
    void shouldRejectBlankEmail() throws Exception {
        CreateUserUseCase useCase = mock(CreateUserUseCase.class);
        MockMvc mockMvc = createMockMvc(useCase);
        String json = """
               {
                 "fullName": "Usuario de Prueba",
                 "email": ""
               }
               """;
        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fields.email")
                        .value("Email is required"));
        verifyNoInteractions(useCase);
    }
}
