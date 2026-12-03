package com.company.smarthelpdesk.infrastructure.entrypoints;
import com.company.smarthelpdesk.application.command.user.CreateUserCommand;
import com.company.smarthelpdesk.application.command.user.CreateUserResult;
import com.company.smarthelpdesk.application.usecase.CreateUserUseCase;
import com.company.smarthelpdesk.infrastructure.entrypoints.rest.user.CreateUserRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/users")
public class UserController {
    private final CreateUserUseCase createUserUseCase;
    public UserController(CreateUserUseCase createUserUseCase) {
        this.createUserUseCase = createUserUseCase;
    }
    @PostMapping
    public ResponseEntity<CreateUserResult> createUser(
            @Valid @RequestBody CreateUserRequest request
    ) {
        CreateUserCommand command = new CreateUserCommand(
                request.fullName(),
                request.email()
        );
        CreateUserResult result =
                createUserUseCase.execute(command);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(result);
    }
}