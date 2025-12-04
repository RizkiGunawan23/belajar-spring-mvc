package rizkigunawan.spring.mvc.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;

@ControllerAdvice
@Slf4j
public class ErrorController {

    // Record khusus untuk field error.
    private record BadRequestErrorResponse (Map<String, List<String>> errors) {}

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<BadRequestErrorResponse> methodArgumentNotValidHandler(MethodArgumentNotValidException exception) {
        Map<String, List<String>> fieldErrors = new HashMap<>();

        exception.getBindingResult().getFieldErrors().forEach((fieldError) -> {
            // Membuat key baru jika belum ada.
            fieldErrors.computeIfAbsent(
                fieldError.getField(), (_) -> new ArrayList<>() 
            ).add(fieldError.getDefaultMessage()); // Memasukkan message ke key tersebut.
        });

        // Sorting message error dari setiap field, karena default-nya memiliki urutan random.
        Map<String, List<String>> sortedFieldErrorMessages = fieldErrors.entrySet().stream()
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                e -> e.getValue().stream()
                    .sorted()
                    .collect(Collectors.toList()),
                (a, b) -> a,    
                HashMap::new   
            ));
        
        return ResponseEntity.badRequest().body(new BadRequestErrorResponse(sortedFieldErrorMessages));
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<BadRequestErrorResponse> constraintViolationExceptionHandler(ConstraintViolationException exception) {
        Map<String, List<String>> constraintViolations = new HashMap<>();

        exception.getConstraintViolations().forEach((constraintViolation) -> {
            // Membuat key baru jika belum ada.
            constraintViolations.computeIfAbsent(
                constraintViolation.getPropertyPath().toString(), (_) -> new ArrayList<>() 
            ).add(constraintViolation.getMessage()); // Memasukkan message ke key tersebut.
        });

        // Sorting message error dari setiap field, karena default-nya memiliki urutan random.
        Map<String, List<String>> sortedConstraintViolationMessages = constraintViolations.entrySet().stream()
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                e -> e.getValue().stream()
                    .sorted()
                    .collect(Collectors.toList()),
                (a, b) -> a,    
                HashMap::new   
            ));
        
        return ResponseEntity.badRequest().body(new BadRequestErrorResponse(sortedConstraintViolationMessages));
    }

}
