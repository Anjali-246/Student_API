package org.example.student.controller;

import org.example.student.Entity.SEntity;
import org.example.student.Service.SService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SCon {

    @Autowired
    private SService ser;

    @PostMapping("/store")
    public SEntity store(@RequestBody SEntity s) {

        return ser.storeData(s);
    }

    @GetMapping("/getall")
    public List<SEntity> getAll() {
        return ser.getAll();
    }
}