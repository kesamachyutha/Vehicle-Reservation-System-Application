package com.vrs.exception;

public class UserControllerException extends RuntimeException{
    private String message;
    public UserControllerException()
    {
    }
    public UserControllerException(String msg)
    {
        super(msg);
        this.message = msg;
    }

}