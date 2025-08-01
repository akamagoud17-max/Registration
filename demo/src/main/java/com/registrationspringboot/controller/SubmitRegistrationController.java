package com.registrationspringboot.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/submit/api")
public class SubmitRegistrationController {

    public void saveMethod(){

        System.out.println("yes submitted");
    }
}
