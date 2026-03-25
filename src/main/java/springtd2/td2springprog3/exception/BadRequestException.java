package springtd2.td2springprog3.exception;

import java.util.List;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
