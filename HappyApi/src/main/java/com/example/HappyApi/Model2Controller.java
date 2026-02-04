package com.example.HappyApi;

import org.springframework.web.bind.annotation.*;

@RestController
public class Model2Controller {


    @GetMapping("/getinfo")
    public Model2 sampleData(){
        Model2 m = new Model2();
        m.setColour("Blue");
        m.setName("Rajini");
        return m;
    }



    @PostMapping("/getinfo")
    public Model2 get(@RequestBody Model2 profile){
        return profile;
    }


}
