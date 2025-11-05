package com.umg.proyect.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("clientes")
public class ClientController {

    @GetMapping("/{id}")
    public ResponseEntity<String> getClient(@PathVariable  String id){
        return ResponseEntity.ok("OK");
    }

    @PostMapping
    public ResponseEntity<String> createClient(String id){
        return ResponseEntity.ok("OK");
    }
}
