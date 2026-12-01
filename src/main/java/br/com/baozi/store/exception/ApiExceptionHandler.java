package br.com.baozi.store.exception;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import org.springframework.web.bind.MethodArgumentNotValidException; import java.util.*;
@RestControllerAdvice public class ApiExceptionHandler{
 @ExceptionHandler(ResourceNotFoundException.class) public ResponseEntity<Map<String,String>> missing(ResourceNotFoundException e){return ResponseEntity.status(404).body(Map.of("erro",e.getMessage()));}
 @ExceptionHandler(MethodArgumentNotValidException.class) public ResponseEntity<Map<String,String>> invalid(MethodArgumentNotValidException e){String m=e.getBindingResult().getFieldErrors().stream().map(x->x.getField()+": "+x.getDefaultMessage()).findFirst().orElse("Dados inválidos");return ResponseEntity.badRequest().body(Map.of("erro",m));}
}