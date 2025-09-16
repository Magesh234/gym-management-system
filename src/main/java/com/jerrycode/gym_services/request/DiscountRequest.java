package com.jerrycode.gym_services.request;

import lombok.Data;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Data
public class DiscountRequest {
    @NotBlank
    private String name;

    @Min(0) @Max(100)
    private double percentage;

    private boolean active;

    @Override
    public String toString() {
        return "DiscountRequest{" +
                "name='" + name + '\'' +
                ", percentage=" + percentage +
                ", active=" + active +
                '}';
    }

}
