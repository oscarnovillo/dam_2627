package org.example.primerspring.ui.controllers;

import jakarta.servlet.http.HttpSession;
import org.example.primerspring.data.CosaRepository;
import org.example.primerspring.domain.modelo.Cosa;
import org.example.primerspring.domain.usecases.CosaServicios;
import org.example.primerspring.domain.usecases.cosa.AddCosaUseCase;
import org.example.primerspring.ui.interceptor.RequiresAuth;
import org.example.primerspring.ui.modelo.CosaPostDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/cosas")
@RequiresAuth
public class RestCosas {

    private final CosaRepository cosaRepository;
    private final CosaServicios cosaServicios;
    private final AddCosaUseCase addCosaUseCase;

    public RestCosas(CosaRepository cosaRepository, CosaServicios cosaServicios, AddCosaUseCase addCosaUseCase) {
        this.cosaRepository = cosaRepository;
        this.cosaServicios = cosaServicios;
        this.addCosaUseCase = addCosaUseCase;
    }


    @GetMapping
    public List<Cosa> listCosas(HttpSession session) {

        return cosaRepository.findAll();

    }


    @GetMapping("/{id}")
    public ResponseEntity<Cosa> listCosas(@PathVariable int id, HttpSession session) {
        if (cosaRepository.findById(id).isPresent()) {
            return  new ResponseEntity<>(cosaRepository.findById(id).get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Cosa newCosas(@RequestBody CosaPostDTO cosa, HttpSession session) {
        addCosaUseCase.newCosa(new Cosa(0,cosa.userId(),cosa.nombre(),cosa.descripcion()));
        return cosaServicios.newCosa(new Cosa(0,cosa.userId(),cosa.nombre(),cosa.descripcion()));
    }

    @PutMapping
    public Cosa updateCosas(@RequestBody Cosa cosa,@RequestParam int id, HttpSession session) {
        return cosaRepository.update(id,cosa).get();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteCosas(@RequestParam int id, HttpSession session) {

        cosaRepository.delete(id,1L);
        return new  ResponseEntity<>(HttpStatus.NO_CONTENT);
    }





}