package com.task.project.services;

import com.task.project.dtos.ErrorResponseDTO;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

/**
 *
 * Глобальный обработчик ошибок кода.
 * Каждая анатация принимает класс ошибки и отлавливает ее
 *  */
@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleGenericException(Exception exception) {
        ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO(
                "Internal server error",
                LocalDateTime.now(),
                exception.getMessage()
        );

        log.error("Global error: ", exception);

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponseDTO);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleNotFoundException(EntityNotFoundException exception) {
        log.error("EntityNotFoundException error: ", exception);

        ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO(
                "Entity not found exception",
                LocalDateTime.now(),
                exception.getMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDTO);
    }

    @ExceptionHandler(exception = {
            IllegalArgumentException.class,
            IllegalStateException.class,
            MethodArgumentNotValidException.class
    })
    public ResponseEntity<ErrorResponseDTO> handleBadRequestException(Exception exception) {
        log.error("EntityNotFoundException error: ", exception);

        ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO(
                "Bad request",
                LocalDateTime.now(),
                exception.getMessage()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponseDTO);
    }
}
