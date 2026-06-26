package pl.kacper.ceztask.handler;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.kacper.ceztask.dto.ErrorResponse;
import pl.kacper.ceztask.exception.PatientAlreadyExistException;
import pl.kacper.ceztask.exception.PatientNotFoundException;
import pl.kacper.ceztask.exception.PrescriptionDoesNotBelongToPatientException;
import pl.kacper.ceztask.exception.PrescriptionNotFoundException;

import java.time.LocalDateTime;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    // 400
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> MethodArgumentNotValidExceptionHandler(MethodArgumentNotValidException ex){
        String message = ex
                .getBindingResult()
                .getFieldErrors()
                .get(0)
                .getDefaultMessage();

        log.warn("Bad Request Exception: {}", message);

        ErrorResponse response = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .error("BAD REQUEST")
                .message(message)
                .build();

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    // 404
    @ExceptionHandler({
            PatientNotFoundException.class,
            PrescriptionNotFoundException.class,
            PrescriptionDoesNotBelongToPatientException.class
    })
    public ResponseEntity<ErrorResponse> NotFoundExceptionHandler(RuntimeException ex){
        log.warn("Not Found Exception: {}", ex.getMessage());

        ErrorResponse response = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.NOT_FOUND.value())
                .error("NOT FOUND")
                .message(ex.getMessage())
                .build();

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    // 409
    @ExceptionHandler(PatientAlreadyExistException.class)
    public ResponseEntity<ErrorResponse> ConflictExceptionHandler(RuntimeException ex){
        log.warn("Conflict Exception: {}", ex.getMessage());

        ErrorResponse response = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.CONFLICT.value())
                .error("CONFLICT")
                .message(ex.getMessage())
                .build();

        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }
}
