package com.jk.dockertest.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DockerController
{

    @GetMapping
    public String getMessage(){
        String msg = "Hello from Docker Controller";
        System.out.println(msg);
        return msg;
    }
}
