package com.company.smarthelpdesk.infrastructure.entrypoints;
import com.company.smarthelpdesk.application.usecase.CreateTicketUseCase;
import com.company.smarthelpdesk.application.usecase.GetTicketByIdUseCase;
import com.company.smarthelpdesk.application.usecase.CloseTicketUseCase;
import com.company.smarthelpdesk.application.usecase.ChangeTicketPriorityUseCase;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
class TicketControllerValidationTest {
    private MockMvc createMockMvc(CreateTicketUseCase useCase) {
        LocalValidatorFactoryBean validator =
                new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();
        return MockMvcBuilders
                .standaloneSetup(new TicketController(
                        useCase,
                        mock(GetTicketByIdUseCase.class),
                        mock(CloseTicketUseCase.class),
                        mock(ChangeTicketPriorityUseCase.class)
                ))
                .setControllerAdvice(new GlobalExceptionHandler())
                .setValidator(validator)
                .build();
    }
    @Test
    void shouldRejectMissingRequiredFields() throws Exception {
        CreateTicketUseCase useCase = mock(CreateTicketUseCase.class);
        MockMvc mockMvc = createMockMvc(useCase);
        String json = """
               {
                 "userId": null,
                 "categoryId": null,
                 "subject": "",
                 "description": "",
                 "priority": null
               }
               """;
        mockMvc.perform(post("/api/tickets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fields.userId").exists())
                .andExpect(jsonPath("$.fields.categoryId").exists())
                .andExpect(jsonPath("$.fields.subject").exists())
                .andExpect(jsonPath("$.fields.description").exists())
                .andExpect(jsonPath("$.fields.priority").exists());
        verifyNoInteractions(useCase);
    }
    @Test
    void shouldRejectShortSubject() throws Exception {
        CreateTicketUseCase useCase = mock(CreateTicketUseCase.class);
        MockMvc mockMvc = createMockMvc(useCase);
        String json = """
               {
                 "userId": "2cc540b3-ad3d-4def-bdfd-fb9c1b014236",
                 "categoryId": "9479a519-aebf-4f3f-9b9b-e1819208b18d",
                 "subject": "PC",
                 "description": "El computador no enciende.",
                 "priority": "HIGH"
               }
               """;
        mockMvc.perform(post("/api/tickets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fields.subject").exists());
        verifyNoInteractions(useCase);
    }
    @Test
    void shouldRejectBlankDescription() throws Exception {
        CreateTicketUseCase useCase = mock(CreateTicketUseCase.class);
        MockMvc mockMvc = createMockMvc(useCase);
        String json = """
               {
                 "userId": "2cc540b3-ad3d-4def-bdfd-fb9c1b014236",
                 "categoryId": "9479a519-aebf-4f3f-9b9b-e1819208b18d",
                 "subject": "Problema con el teclado",
                 "description": "",
                 "priority": "MEDIUM"
               }
               """;
        mockMvc.perform(post("/api/tickets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fields.description").exists());
        verifyNoInteractions(useCase);
    }
}
