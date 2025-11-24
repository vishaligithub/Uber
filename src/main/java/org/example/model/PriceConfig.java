package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PriceConfig {

    private int baseFare;
    private int pricePerKm;
    private int pricePerMin;
}
