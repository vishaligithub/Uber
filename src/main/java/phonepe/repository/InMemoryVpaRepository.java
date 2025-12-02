package phonepe.repository;

import phonepe.model.Vpa;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryVpaRepository implements VpaRepository{

    private final Map<String, Vpa> vpaMap = new ConcurrentHashMap<>(Map.of("vpa1",new Vpa()));

    @Override
    public void save(Vpa vpa) {
        vpaMap.put(vpa.getVpaAddress(), vpa);
    }

    @Override
    public Vpa find(String vpaAddress) {
        return vpaMap.get(vpaAddress);
    }
}
