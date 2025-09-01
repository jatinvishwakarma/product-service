package com.revision.product.exception;

import com.revision.product.dto.ExceptionResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@ControllerAdvice
//if any exp occur this will handle all of it with its methods that's why we use it
public class GlobalExceptionHandler {
    //this will handle all this kind of exp, and we don't have to use try catch block in everywhere
    @ExceptionHandler(CategoryAlreadyExist.class)
    //we are making this because if we get any error wo we'll know from which API we are getting this and what is the error code
    //we are using web request because it'll get all the details about the error
    public ResponseEntity<ExceptionResponseDTO> handleAllCategoryExistException(CategoryAlreadyExist exist, WebRequest webRequest){
        ExceptionResponseDTO exceptionResponseDTO=new ExceptionResponseDTO(
                webRequest.getDescription(false),
                HttpStatus.CONFLICT,
                exist.getMessage(),
                LocalDateTime.now()
                );
        //we are returning the exceptionResponseDTO
        return ResponseEntity.status(HttpStatus.CONFLICT).body(exceptionResponseDTO);
    }
    @ExceptionHandler(CategoryNotFound.class)
    public ResponseEntity<ExceptionResponseDTO>categoryNotFoundException(CategoryNotFound exist,WebRequest webRequest){
        ExceptionResponseDTO exceptionResponseDTO=new ExceptionResponseDTO(
                webRequest.getDescription(false),
                HttpStatus.NOT_FOUND,
                exist.getMessage(),
                LocalDateTime.now()
        );
        //we are returning the exceptionResponseDTO
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exceptionResponseDTO);
    }

    //now we are going to make a method which can handle exp at the runtime
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponseDTO>handleGlobalException(Exception e,WebRequest webRequest){
        ExceptionResponseDTO exceptionResponseDTO=new ExceptionResponseDTO(
                webRequest.getDescription(false),
                HttpStatus.INTERNAL_SERVER_ERROR,
                e.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(exceptionResponseDTO);
    }
}
