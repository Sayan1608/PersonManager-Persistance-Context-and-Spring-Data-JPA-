package com.people.management.dto;

import com.people.management.enums.BloodGroup;
import lombok.Data;

@Data
public class BloodGroupStats {
    private final BloodGroup bloodGroup;
    private final long count;
}
