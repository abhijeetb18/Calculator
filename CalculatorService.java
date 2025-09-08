package com.example.calculator.service;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService 
{

    public double calculate(double num1, double num2, String operation) 
    {
        return switch (operation.toLowerCase()) 
        		
        		{
        			case "add" -> add(num1, num2);
        			case "subtract" -> subtract(num1, num2);
        			case "multiply" -> multiply(num1, num2);
        			case "divide" -> divide(num1, num2);
        			case "power" -> power(num1, num2);
        			case "sqrt" -> sqrt(num1);
        			default -> throw new IllegalArgumentException("Invalid operation: " + operation);
        };
    }

    private double add(double a, double b) 
    {
        return a + b;
    }

    private double subtract(double a, double b) 
    {
        return a - b;
    }

    private double multiply(double a, double b) 
    {
        return a * b;
    }

    private double divide(double a, double b) 
    {
        if (b == 0) 
        {
            throw new ArithmeticException("Division by zero is not allowed");
        }
        return a / b;
    }

    private double power(double base, double exponent) 
    {
        return Math.pow(base, exponent);
    }

    private double sqrt(double number) 
    {
        if (number < 0) 
        {
            throw new IllegalArgumentException("Square root of negative number is not allowed");
        }
        return Math.sqrt(number);
    }
}