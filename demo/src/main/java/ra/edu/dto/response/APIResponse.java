package ra.edu.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
public class APIResponse<T,E> {
    private boolean success;
    private String message;
    private T data;
    private E errors;
    private final LocalDateTime timestamp = LocalDateTime.now();
}
