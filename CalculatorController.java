package com.example.calculator.controller;

import com.example.calculator.entity.CalculationRequest;
import com.example.calculator.service.CalculatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/calculator")
public class CalculatorController {

    @Autowired
    private CalculatorService calculatorService;

    @GetMapping
    public String showCalculator(Model model) 
    {
        model.addAttribute("request", new CalculationRequest());
        return "calculator";
    }

    @PostMapping("/calculate")
    public String calculate(@ModelAttribute CalculationRequest request, Model model) 
    {
        try 
        {
            double result = calculatorService.calculate(
                request.getNum1(), 
                request.getNum2(), 
                request.getOperation());
            
            model.addAttribute("result", result);
            model.addAttribute("success", true);
        } 
        
        catch (Exception e) 
        {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("success", false);
        }
        
        model.addAttribute("request", request);
        return "calculator";
    }

    @PostMapping("/api/calculate")
    @ResponseBody
    public ResponseEntity<?> calculateApi(@RequestBody CalculationRequest request) 
    {
        try 
        {
            double result = calculatorService.calculate(
                request.getNum1(), 
                request.getNum2(), 
                request.getOperation());

            return ResponseEntity.ok().body(new ApiResponse(true, "Calculation successful", result));
        }
        catch (Exception e) 
        {
            return ResponseEntity.badRequest()
                .body(new ApiResponse(false, e.getMessage(), null));
        }
    }

    
    public static class ApiResponse 
    {
        private boolean success;
        private String message;
        private Double result;

        public ApiResponse(boolean success, String message, Double result) 
        {
            this.success = success;
            this.message = message;
            this.result = result;
        }

       
        public boolean isSuccess() 
        {
        	return success; 
        }
        
        public String getMessage() 
        { 
        	return message;
        }
        
        public Double getResult() 
        {
        	return result; 
        }
    }
}