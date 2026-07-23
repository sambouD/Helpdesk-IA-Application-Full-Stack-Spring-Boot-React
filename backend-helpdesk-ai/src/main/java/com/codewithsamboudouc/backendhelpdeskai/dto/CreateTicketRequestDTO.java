package com.codewithsamboudouc.backendhelpdeskai.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateTicketRequestDTO {

    private String title;
    private String description;

}
