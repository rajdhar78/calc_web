package com.example.calculator;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/calc")
@CrossOrigin(origins = "http://localhost:3000")  // allow React
public class CalculatorController {

    @GetMapping("/add")
    public int add(@RequestParam(name = "num1") int num1,
                   @RequestParam(name = "num2") int num2) {
        return num1 + num2;
    }

    @GetMapping("/subtract")
    public int subtract(@RequestParam(name = "num1") int num1,
                        @RequestParam(name = "num2") int num2) {
        return num1 - num2;
    }

    @GetMapping("/multiply")
    public int multiply(@RequestParam(name = "num1") int num1,
                        @RequestParam(name = "num2") int num2) {
        return num1 * num2;
    }

    @GetMapping("/divide")
    public String divide(@RequestParam(name = "num1") int num1,
                         @RequestParam(name = "num2") int num2) {
        if (num2 == 0) {
            return "Error: Division by zero is not allowed!";
        }
        return String.valueOf(num1 / num2);
    }
}
