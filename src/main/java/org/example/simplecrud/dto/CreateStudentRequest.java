package org.example.simplecrud.dto;

import jakarta.validation.constraints.*;

public record CreateStudentRequest(@NotBlank String stu_name, @NotNull @Min(6) @Max(20) Integer stu_age, @NotNull @Positive Integer stu_id,@NotNull  Boolean isActive){
}
