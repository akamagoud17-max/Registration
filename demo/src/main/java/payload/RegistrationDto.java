package payload;


import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RegistrationDto {

@Size(min=4, message="minimum 4 characters should be there")
    private String name;

    @Email(message = "Invalid email")
    @NotBlank
    private String email;

@Size(min=10, max=10, message="should be 10 digits")
    private String mobile;
}
