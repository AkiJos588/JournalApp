package com.ED.journalApp.Error;

public class CreationFailure extends RuntimeException{
    public CreationFailure(String message)
    {
        super(message);
    }
}
