package br.com.baozistore.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.LinkedHashMap;
import java.util.Map;
@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<Map<String,String>> naoEncontrado(RecursoNaoEncontradoException ex) {
        Map<String,String> body = new LinkedHashMap<>(); body.put("erro", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> dadosInvalidos(MethodArgumentNotValidException ex) {
        Map<String,String> body = new LinkedHashMap<>();
        String mensagem = ex.getBindingResult().getFieldErrors().stream().findFirst().map(e -> e.getDefaultMessage()).orElse("Dados inválidos");
        body.put("erro", mensagem); return ResponseEntity.badRequest().body(body);
    }
}
