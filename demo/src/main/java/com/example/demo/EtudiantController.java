package com.example.demo;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/etudiants")
public class EtudiantController {
    private final EtudiantService service;
    public EtudiantController(EtudiantService service) {
        this.service = service;
    }
    @GetMapping
    public List<Etudiant> getAll(){
        return service.getAll();
    }
    @GetMapping("/{id}")

    public Etudiant getById(@PathVariable long id){
        return service.getById(id).orElse(null);
    }

    @PostMapping
    public Etudiant add (@RequestBody Etudiant e){
        return service.save(e);
    }
    @PutMapping("/{id}")
    public Etudiant update(@PathVariable Long id, @RequestBody Etudiant e){
        e.setId(id);
        return service.save(e);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }
}

