package org.example.strategy.pricing;

import org.example.model.TripRequest;
import org.example.model.ZonePriceConfig;
import org.example.model.ZoneType;
import org.example.service.ZoneService;

import java.util.Map;

public class GeoBasedPricingStrategy implements PricingStrategy {

    private final ZoneService zoneService;

    public GeoBasedPricingStrategy(ZoneService zoneService){
        this.zoneService = zoneService;
    }

    private final Map<ZoneType, ZonePriceConfig> zonePriceConfigMap = Map.of(
            ZoneType.CITY, new ZonePriceConfig(0, 1.0),
            ZoneType.AIRPORT, new ZonePriceConfig(50, 1.2));

    @Override
    public double calculatePrice(TripRequest tripMetaData, double currentfare) {

        ZoneType zone = zoneService.resolveZone(tripMetaData.getDrop());
        ZonePriceConfig config = zonePriceConfigMap.get(zone);
        if (config==null){
            throw new RuntimeException("Config not present");
        }
        currentfare = currentfare*config.getMultiplier() + config.getFixedCharge();
        return currentfare;
    }
}
