package com.example.HappyApi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HappyController {

    @GetMapping("/display")
    public String display(){
        return " Hi , Welcome to SpringBoot <br> <img src = https://images.squarespace-cdn.com/content/v1/5e10bdc20efb8f0d169f85f9/09943d85-b8c7-4d64-af31-1a27d1b76698/arrow.png> ";
    }

    @GetMapping("/displayWithName/{name}")
    public String displayWithName(@PathVariable String name){
        return " Hi , Welcome to SpringBoot " +name+" <br> <img src = https://images.squarespace-cdn.com/content/v1/5e10bdc20efb8f0d169f85f9/09943d85-b8c7-4d64-af31-1a27d1b76698/arrow.png> ";
    }

    @GetMapping("/MyAmstrongNoChecker/{n}")
    public String checkArmstrong(@PathVariable int n) {
          int og, rem=0, res = 0, digit = 0;

        og = n;

        for (int i = 0; og != 0; og /= 10) {
            digit++;

            og = n;

            while (og != 0)

                rem = og % 10;
            res += Math.pow(rem, digit);


        }
        if (res == n)
            return n + " is an Armstrong number.";
        else
            return n + " is not an Armstrong number.";
    }

        @GetMapping("/AllInOne/{name}/{n}")
        public String AllinOne(@PathVariable String name , @PathVariable int n) {
            int  og, rem=0, res = 0, digit = 0;

            og = n;

            for (int i = 0; og != 0; og /= 10) {
                digit++;

                og = n;

                while (og != 0)

                    rem = og % 10;
                res += Math.pow(rem, digit);


            }
            if (res == n)
                return "Hi , Welcome to SpringBoot " + name + " <br> <img src = https://images.squarespace-cdn.com/content/v1/5e10bdc20efb8f0d169f85f9/09943d85-b8c7-4d64-af31-1a27d1b76698/arrow.png> " + n + " is an Armstrong number.";
            else
                return " Hi , Welcome to SpringBoot " + name + " <br> <img src = https://images.squarespace-cdn.com/content/v1/5e10bdc20efb8f0d169f85f9/09943d85-b8c7-4d64-af31-1a27d1b76698/arrow.png>"+ n + " is not an Armstrong number.";

        }
        @GetMapping("/printInt/{n1}/{n2}/{n3}")
    public String printInt(@PathVariable float n1 , @PathVariable float n2 , @PathVariable float n3){
        float sum = n1+n2+n3;
        if(sum>100){
            return ""+sum;
        }else{
            return n1 +" "+ n2+" "+ n3;
        }
        }



}
