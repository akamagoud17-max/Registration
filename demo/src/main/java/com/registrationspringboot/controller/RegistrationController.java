package com.registrationspringboot.controller;

import com.registrationspringboot.entity.Registration;
import com.registrationspringboot.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import payload.RegistrationDto;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reg")
public class RegistrationController {

    private RegistrationService service;
    RegistrationController(RegistrationService service){

        this.service=service;
    }

    //http://localhost:8080/api/v1/reg
    @PostMapping
    public ResponseEntity<?> saveReg(@Valid @RequestBody RegistrationDto reg, BindingResult result) {
       if(result.hasErrors()){
           return new ResponseEntity<>(result.getFieldError().getDefaultMessage(), HttpStatus.CREATED);
       }
        RegistrationDto registration=service.saveRegistration(reg);
        return new ResponseEntity<>(registration, HttpStatus.CREATED);
    }

    //http://localhost:8080/api/v1/reg
       @GetMapping
    public List<RegistrationDto> getAll(){
           List<RegistrationDto>  reg=service.getAllDetails();

        return reg;
    }

    //http://localhost:8080/api/v1/reg/1
    @GetMapping("/{id}")
    public  ResponseEntity<RegistrationDto> getRecordById(@PathVariable long id){
        RegistrationDto dto=  service.getDataById(id);

        return new ResponseEntity<>(dto, HttpStatus.OK);
    }


    //http://localhost:8080/api/v1/reg/id?id=4
    @DeleteMapping("/id")
public ResponseEntity<String> deletByIdFromData(@RequestParam long id){
        service.deleteByIdFromReg(id);
        return new ResponseEntity<>("record has been deleted",HttpStatus.OK);

}

    //http://localhost:8080/api/v1/reg
    @PutMapping("/{id}")
    public ResponseEntity<RegistrationDto> updateData(@PathVariable long id, @RequestBody RegistrationDto reg) {

        RegistrationDto registration=service.updateData(id, reg);
        return new ResponseEntity<>(registration, HttpStatus.OK);
    }
}
