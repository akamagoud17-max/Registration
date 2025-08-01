package com.registrationspringboot.service;

import com.registrationspringboot.entity.Registration;
import com.registrationspringboot.exception.ResourceNotFoundException;
import com.registrationspringboot.repository.RegistrationRepository;
import org.springframework.stereotype.Service;

import payload.RegistrationDto;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RegistrationService {

    private RegistrationRepository repo;

    RegistrationService(RegistrationRepository repo) {
        this.repo = repo;

    }
    Registration mapToEntity(RegistrationDto dto){
        Registration re=new Registration();
        re.setName(dto.getName());
        re.setMobile(dto.getMobile());
        re.setEmail(dto.getEmail());
        return re;
    }
    RegistrationDto mapToDto(Registration reg){
        RegistrationDto re=new RegistrationDto();
        re.setName(reg.getName());
        re.setMobile(reg.getMobile());
        re.setEmail(reg.getEmail());
        return re;

    }

    public RegistrationDto saveRegistration(RegistrationDto registration) {

        Registration reg=mapToEntity(registration);
        Registration saved = repo.save(reg);
        RegistrationDto dto=mapToDto(saved);
        return dto;
    }

    public List<RegistrationDto> getAllDetails(){
        List<Registration> reg=repo.findAll();
        List<RegistrationDto> dto=reg.stream().map(x->mapToDto(x)).collect(Collectors.toList());
        return dto;
    }

    public void deleteByIdFromReg(long id){
        repo.deleteById(id);

    }

    public RegistrationDto updateData( long id, RegistrationDto reg){

        Registration registration= repo.findById(id).get();

        Registration registration1=mapToEntity(reg);
        registration1.setId(registration.getId());
        Registration savedEntity=repo.save(registration1);

        RegistrationDto registrationDto=mapToDto(savedEntity);

        return registrationDto;

    }

    public RegistrationDto getDataById(long id) {
        Registration reg= repo.findById(id).
                orElseThrow(()-> new ResourceNotFoundException("Sorry! Unable to find Record"));  //supplier FI

        return mapToDto(reg);
    }
}
