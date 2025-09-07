package com.universidad.crud3.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.universidad.crud3.exception.DocenteNotFoundException;
import com.universidad.crud3.model.Docente;
import com.universidad.crud3.repository.DocenteRepository;

@Service
public class DocenteService {
    private final DocenteRepository repository;

    public DocenteService(DocenteRepository repository) {
        this.repository = repository;
    }

    public List<Docente> getAllDocentes() {
        return repository.findAll();
    }

    public Docente getDocenteById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new DocenteNotFoundException(id));
    }

    public Docente createDocente(Docente newDocente) {
        return repository.save(newDocente);
    }

    public Docente updateDocente(Long id, Docente docenteDetails) {
        return repository.findById(id)
                .map(docente -> {
                    docente.setNombre(docenteDetails.getNombre());
                    docente.setPaterno(docenteDetails.getPaterno());
                    docente.setMaterno(docenteDetails.getMaterno());
                    docente.setSalario(docenteDetails.getSalario());
                    return repository.save(docente);
                })
                .orElseThrow(() -> new DocenteNotFoundException(id));
    }

    public void deleteDocente(Long id) {
        if (!repository.existsById(id)) {
            throw new DocenteNotFoundException(id);
        }
        repository.deleteById(id);
    }
}
