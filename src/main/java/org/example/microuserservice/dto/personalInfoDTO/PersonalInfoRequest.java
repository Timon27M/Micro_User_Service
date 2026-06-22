package org.example.microuserservice.dto.personalInfoDTO;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;


import java.time.LocalDate;

public record PersonalInfoRequest (
        @NotNull(message = "Дата рождения обязательна")
        @Past(message = "Дата рождения должна быть в прошлом")
        @JsonFormat(pattern = "yyyy-MM-dd")
        LocalDate dateOfBirth,

        @NotNull(message = "Страна обьязательна")
        @Size(min = 3, max = 40)
        String country,

        @NotNull(message = "Гражданство обьязательно")
        @Size(min = 3, max = 40)
        String citizenship
    ) {}


