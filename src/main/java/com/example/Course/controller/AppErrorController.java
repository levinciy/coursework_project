/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Course.controller;

import jakarta.servlet.http.HttpServletRequest;
import java.util.Map;
import org.springframework.boot.web.error.ErrorAttributeOptions;
import org.springframework.boot.web.servlet.error.ErrorAttributes;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.context.request.ServletWebRequest;



/**
 *
 * @author leva_
 */
@Controller
public class AppErrorController implements ErrorController {
    private final ErrorAttributes errorAttributes;

    public AppErrorController(ErrorAttributes errorAttributes) {
        this.errorAttributes = errorAttributes;
    }

    @GetMapping("/error")
public String handleError(Model model, HttpServletRequest request) {
    Map<String, Object> errorMap = errorAttributes.getErrorAttributes(
        new ServletWebRequest(request),
        ErrorAttributeOptions.of(ErrorAttributeOptions.Include.MESSAGE)
    );
    model.addAttribute("errorCode", errorMap.get("status"));
    model.addAttribute("errorMessage", errorMap.get("message"));
    return "error";
}


    public String getErrorPath() {
        return "/error";
    }
}