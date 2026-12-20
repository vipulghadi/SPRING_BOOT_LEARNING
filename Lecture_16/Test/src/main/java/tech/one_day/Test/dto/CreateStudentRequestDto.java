package tech.one_day.Test.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CreateStudentRequestDto {
    @Size(min=2,max = 150,message = "name length should be between 2 to 150")
    @NotBlank(message = "name should not be blank")
    private  String name;

    @NotNull(message = "email should not be null")
    @Email(message = "enter valid email")
    private  String email;
}
