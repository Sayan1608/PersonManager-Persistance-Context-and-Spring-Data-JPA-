package com.people.management.dto;

import com.people.management.enums.BloodGroup;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CPersonInfo {
    Long id;
    String name;
    BloodGroup bloodGroup;
}
