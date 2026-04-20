package com.CA234;

import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

@Service
public class HelloService {

    public String homepage() {
        return "home";   //view name - page
    }
}

