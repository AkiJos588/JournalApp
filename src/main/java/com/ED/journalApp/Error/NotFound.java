package com.ED.journalApp.Error;

public class NotFound extends RuntimeException{
    public NotFound(String message)
    {
        super(message);
    }
}
