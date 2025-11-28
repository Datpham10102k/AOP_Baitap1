package com.example.baitap2.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BadWordException.class)
    public String handleBadWord(BadWordException ex, Model model) {
        model.addAttribute("error", ex.getMessage());
        return "error"; // tên file error.jsp hoặc error.html
    }
}
