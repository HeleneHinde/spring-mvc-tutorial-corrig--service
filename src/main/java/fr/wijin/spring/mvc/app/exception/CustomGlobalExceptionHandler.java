package fr.wijin.spring.mvc.app.exception;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class CustomGlobalExceptionHandler extends ResponseEntityExceptionHandler {

	// error handle for @Valid
	@Override
	protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
			HttpHeaders headers, HttpStatusCode status, WebRequest request) {

		Map<String, Object> body = new LinkedHashMap<>();
		body.put("timestamp", new Date());
		body.put("status", status.value());

		// Get all errors with field and message
		List<Map<String, String>> errors = ex.getBindingResult().getFieldErrors().stream()
				.map(error -> {
					Map<String, String> err = new LinkedHashMap<>();
					err.put("field", error.getField());
					err.put("message", error.getDefaultMessage()+ " : "+ error.getRejectedValue());
					return err;
				})
				.collect(Collectors.toList());
		body.put("errors", errors);

		return new ResponseEntity<>(body, headers, status);

	}

	@ExceptionHandler(ErreurDeValidation.class)
	public ResponseEntity<Object> handleErreurDeValidation(ErreurDeValidation ex, WebRequest request) {
		Map<String, Object> body = new LinkedHashMap<>();
		body.put("timestamp", new Date());
		body.put("status", 422);
		body.put("error", "Erreur de validation");
		body.put("details", ex.getMessage());
		body.put("Erreur", ex.getList().toString());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).contentType(MediaType.APPLICATION_JSON).body(body);
	}

	@ExceptionHandler(NonTrouve.class)
	public ResponseEntity<Object> handleNonTrouve( NonTrouve ex, WebRequest request){
		LocalDateTime heure = LocalDateTime.now();
		Map<String, Object> body = new LinkedHashMap<>();
		body.put("when", heure.toString());
		body.put("message", ex.getMessage());
		body.put("key", ex.getKey());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).contentType(MediaType.APPLICATION_JSON).body(body);
	}

}
