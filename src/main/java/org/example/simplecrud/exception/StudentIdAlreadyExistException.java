package org.example.simplecrud.exception;

public class StudentIdAlreadyExistException extends RuntimeException {
    public StudentIdAlreadyExistException(String message) {
        super(message);
    }
}
