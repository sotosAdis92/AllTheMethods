package com.example.allTheMethods.exception;

import java.io.IOException;

public class FileDeleteFailedException extends RuntimeException {
    public FileDeleteFailedException(IOException message) {
        super(message);
    }
}
