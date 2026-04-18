package com.CA234;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

//@RestController   // web controller   req -> res
@Controller
public class HelloController {
//    @GetMapping("/welcome")     //localhost:8080/welocme
    @RequestMapping(method = RequestMethod.GET , path = "/welcome")
    @ResponseBody   // JSON FORMAT
    public String hello(){
        return "Hello Springboot CA234...";
    }
}
