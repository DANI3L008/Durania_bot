package com.duran.ia.repository;

import com.duran.ia.model.EmergencyCase;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InMemoryCaseRepository {

    private final List<EmergencyCase> cases = new ArrayList<>();

    public void save(EmergencyCase c) {
        cases.add(c);
        System.out.println("[REPO] Caso guardado: " + c.getCaseId());
    }

    public List<EmergencyCase> listAll() {
        return new ArrayList<>(cases);
    }
}
