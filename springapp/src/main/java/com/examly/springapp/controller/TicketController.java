package com.examly.springapp.controller;

import org.springframework.data.annotation.Id;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Ticket;

@RestController

@RequestMapping("/tickets")
public class TicketController {

    @GetMapping("/{id}")
    public Ticket getTicketById(@PathVariable Long id){
        return null;
    }
    
}

