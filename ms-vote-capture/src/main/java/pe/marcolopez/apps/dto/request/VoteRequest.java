package pe.marcolopez.apps.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record VoteRequest(

    @NotBlank(message = "Voter ID es requerido")
    String voterId,

    @NotBlank(message = "Poll ID es requerido")
    String pollId,

    @NotBlank(message = "Option ID es requerido")
    String optionId,

    @NotBlank(message = "Email es requerido")
    @Email(message = "Email no es válido")
    String email
) {
}
