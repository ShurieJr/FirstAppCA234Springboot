package com.CA234;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {
    private final HelloService service;

    public HelloController(HelloService service) {
        this.service = service;
    }

    @GetMapping("/home")
    public String getHome( Model model) {
        model.addAttribute(
                "message" ,
                "Jamhuriya university"
        );
        return service.homepage();
    }

    //ResponseEntity
//    @GetMapping("/created")
//    @ResponseBody
//    public ResponseEntity<String> getCreated(){
//        return ResponseEntity.status(HttpStatus.CREATED).body("Created");
//    }
}
