package org.example.primerspring.domain.usecases.cosa;

import org.example.primerspring.data.CosaRepository;
import org.example.primerspring.domain.modelo.Cosa;
import org.springframework.stereotype.Service;

@Service
public class AddCosaUseCase {


    private final CosaRepository cosaRepository;

    public AddCosaUseCase(CosaRepository cosaRepository) {

        this.cosaRepository = cosaRepository;
    }

    public Cosa newCosa(Cosa cosa) {
        return cosaRepository.save(cosa);
    }

}
