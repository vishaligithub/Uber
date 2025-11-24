package org.example.strategy.pricing;

import org.example.model.TripRequest;
import org.example.model.TripType;
import org.example.service.SurgeService;
import org.example.service.ZoneService;
import org.example.strategy.distance.DistanceStrategy;

import java.util.ArrayList;
import java.util.List;

public class PricingRuleFactory {



    public static List<PricingStrategy> selectRules(TripRequest tripRequest, DistanceStrategy distanceStrategy,
                                                    ZoneService zoneService, SurgeService surgeService){

        List<PricingStrategy> rules = new ArrayList<>();
        //base strategy selection
        if (tripRequest.getTripType().equals(TripType.INTERCITY)){
            rules.add(new InterCityPricingStrategy(distanceStrategy));
        }else {
            rules.add(new BasicPricingStrategy(distanceStrategy));
        }
        rules.add(new GeoBasedPricingStrategy(zoneService));
        rules.add(new SurgePricingStrategy(surgeService));
        return rules;
    }

}
