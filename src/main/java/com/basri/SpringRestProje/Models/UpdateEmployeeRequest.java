package com.basri.SpringRestProje.Models;

import lombok.*;

@Setter
@NoArgsConstructor
@Getter
@AllArgsConstructor
public class UpdateEmployeeRequest {
    private String firstName;
    private String lastName;
}
