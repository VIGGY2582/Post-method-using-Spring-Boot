package com.example.HappyApi;

import org.springframework.web.bind.annotation.*;

@RestController
public class Model2Controller {
    @PostMapping("/getinfo")
    public Model2 get(@RequestBody Model2 profile){
        return profile;
    }


}
