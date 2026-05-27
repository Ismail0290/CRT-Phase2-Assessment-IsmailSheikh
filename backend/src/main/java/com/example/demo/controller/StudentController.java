package com.example.demo.controller;

import com.example.demo.dto.StudentRequest;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentController {

	@PostMapping
	public ResponseEntity<?> createStudent(@Valid @RequestBody StudentRequest studentRequest,
			BindingResult bindingResult) {
		if (bindingResult.hasErrors()) {
			List<String> errors = bindingResult.getFieldErrors()
					.stream()
					.map(error -> error.getField() + ": " + error.getDefaultMessage())
					.toList();

			return ResponseEntity.badRequest().body(errors);
		}

		return ResponseEntity.status(HttpStatus.CREATED).build();
	}
}
