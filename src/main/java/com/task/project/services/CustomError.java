package com.task.project.services;

public class CustomError {
    private String message;

    {
        message = "something went wrong";
    }

    public CustomError() {
    }

    public CustomError(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
