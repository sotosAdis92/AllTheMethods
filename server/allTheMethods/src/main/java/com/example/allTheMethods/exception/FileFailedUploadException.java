package com.example.allTheMethods.exception;

import java.io.IOException;

public class FileFailedUploadException extends RuntimeException {
    public FileFailedUploadException(IOException message) {
        super(message);
    }
}
