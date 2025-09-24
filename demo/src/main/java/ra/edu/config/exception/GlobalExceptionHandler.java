package ra.edu.config.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ra.edu.dto.response.APIResponse;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<APIResponse<Object,String>> handleNotFoundException(NotFoundException e) {
        APIResponse<Object,String> response = new APIResponse<>();
        response.setSuccess(false);
        response.setMessage("Load data fail");
        response.setErrors(e.getMessage());
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND); // 404
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<APIResponse<Object,Object>> handleValidateException(MethodArgumentNotValidException e) {
        Map<String, String> errors = new HashMap<>();

        e.getFieldErrors().forEach(err->{
            errors.put(err.getField(), err.getDefaultMessage());
        });
        APIResponse<Object,Object> response = new APIResponse<>();
        response.setSuccess(false);
        response.setMessage("add data false");
        response.setErrors(errors);
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST); // 400
    }
    @ExceptionHandler(ConflictDataException.class)
    public ResponseEntity<APIResponse<Object,Object>> handleConflictDataException(ConflictDataException e) {

        APIResponse<Object,Object> response = new APIResponse<>();
        response.setSuccess(false);
        response.setMessage("add data false");
        response.setErrors("Title with : "+e.getMessage());
        return new ResponseEntity<>(response, HttpStatus.CONFLICT); // 409
    }
}
