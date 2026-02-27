package com.example.demo;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;


@Service
public class EtudiantService {

    private final EtudiantRepository repository;

    public EtudiantService(EtudiantRepository repository) {
        this.repository = repository;
    }

    public List<Etudiant> getAll(){
        return repository.findAll();
    }

    public Etudiant save(Etudiant e){
        return repository.save(e);
    }

    public Optional<Etudiant> getById(Long id){
        return repository.findById(id);
    }

    public void delete(Long id){
        repository.deleteById(id);
    }

}
