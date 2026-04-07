package cl.duoc.parcial01.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.parcial01.model.MedicalRequest;
import cl.duoc.parcial01.service.MedicalRequestService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/v1/request")
public class MedicalRequestController {

    private final MedicalRequestService service;

    public MedicalRequestController(MedicalRequestService service){
        this.service = service;
    }

    private Map<String, Object> buildResponse(int code, String message, Object data){
        Map<String, Object> response = new HashMap<>();
        response.put("code", code);
        response.put("message", message);
        response.put("data", data);
        return response;
    }

    //Agregar
    @PostMapping
    public ResponseEntity<Map<String,Object>> createRequest(@Valid @RequestBody MedicalRequest request){
        MedicalRequest saved = service.save(request);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(buildResponse(201, "Elemento creado exitosamente", saved));
    }

    //Listar Todos
    @GetMapping
    public ResponseEntity<Map<String,Object>> GetAllRequest(){
        List<MedicalRequest> request = service.findAll();
        return ResponseEntity
            .ok(buildResponse(200, "Listado de elementos", request));
    }


}
