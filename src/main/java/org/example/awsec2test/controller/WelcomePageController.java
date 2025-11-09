package org.example.awsec2test.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomePageController {

    @GetMapping("/")
    public String getDefaultWelcomePage(HttpServletRequest httpServletRequest){
        return "Remote Host: "+httpServletRequest.getRemoteHost();
    }
}
