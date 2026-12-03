package org.example.primerspring.domain.usecases;

import jakarta.servlet.http.HttpSession;
import jakarta.websocket.server.ServerEndpoint;
import org.example.primerspring.data.CosaRepository;
import org.example.primerspring.domain.modelo.Cosa;
import org.example.primerspring.ui.modelo.CosaPostDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class CosaServicios {

    private final CosaRepository cosaRepository;

    public CosaServicios(CosaRepository cosaRepository) {
        this.cosaRepository = cosaRepository;
    }


    public Cosa newCosa(Cosa cosa) {

        //validacion


        return cosaRepository.save(cosa);
    }

}
