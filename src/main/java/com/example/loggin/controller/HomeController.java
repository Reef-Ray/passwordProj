package com.example.loggin.controller;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.nio.file.Files;

@RestController
public class HomeController {

    @GetMapping("/")
    public ResponseEntity<String> home() throws IOException {
        Resource resource = new ClassPathResource("stuff.html");
        String html = Files.readString(resource.getFile().toPath());
        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_HTML)
                .body(html);
    }
}
//auto generated thingy dont touch or its weird