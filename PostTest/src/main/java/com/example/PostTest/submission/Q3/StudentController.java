package com.example.PostTest.submission.Q3;

import jakarta.validation.Valid;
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
    public ResponseEntity<?> create(@Valid @RequestBody CreateStudentRequest req, BindingResult br) {
        if (br.hasErrors()) {
            String msg = br.getFieldErrors().stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .findFirst()
                .orElse("Validation failed");
            return ResponseEntity.badRequest().body(msg);
        }

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}

