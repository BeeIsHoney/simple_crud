package org.example.simplecrud.exception;

public class StudentNotFoundException extends  RuntimeException{
    public  StudentNotFoundException(String message){
        super(message);
    }
}
