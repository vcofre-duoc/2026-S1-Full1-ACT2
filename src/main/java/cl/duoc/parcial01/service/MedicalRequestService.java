package cl.duoc.parcial01.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import cl.duoc.parcial01.model.MedicalRequest;
import cl.duoc.parcial01.repository.MedicalRequestRepository;

@Service
public class MedicalRequestService {

    private final MedicalRequestRepository repository;

    public MedicalRequestService(MedicalRequestRepository repository){
        this.repository = repository;
    }

    //agregar
    public MedicalRequest save(MedicalRequest request){
        return repository.save(request);
    }

    //buscar por id
    public Optional<MedicalRequest> findById(Long id){
        return repository.findById(id);
    }

    //buscar todos
    public List<MedicalRequest> findAll(){
        return repository.findAll();
    }

    //Actualizar
    public MedicalRequest update(Long id, MedicalRequest request){
        return repository.update(id, request);
    }

    //eliminar
    public void deleteById(Long id){
        repository.deleteById(id);
    }

    //verificar si existe
    public boolean existsById(Long id){
        return repository.existsById(id);
    }

    //Buscr por rut
    public Optional<MedicalRequest> findByRut(String rut){
        return repository.findByRut(rut);
    }

}
