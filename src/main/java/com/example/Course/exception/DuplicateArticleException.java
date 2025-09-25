/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Course.exception;

/**
 *
 * @author leva_
 */
public class DuplicateArticleException extends RuntimeException{
    public DuplicateArticleException(String message) {
        super(message);
    }
}
