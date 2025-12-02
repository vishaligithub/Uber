package phonepe.repository;

import phonepe.model.Vpa;

public interface VpaRepository {

    void save(Vpa vpa);
    Vpa find(String vpaAddress);
}
