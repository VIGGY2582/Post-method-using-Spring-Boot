package com.example.HappyApi;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class Model2Controller {

    private List<Model2> store = new ArrayList<>();
    @PostMapping("/getinfo")
    public Model2 addData(@RequestBody Model2 data){
        store.add(data);
        return data;
    }

    @GetMapping("/getinfo")
    public List<Model2> getAll(){
        return store;
    }




}
