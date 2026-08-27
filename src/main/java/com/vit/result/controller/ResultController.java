package com.vit.result.controller;

import com.vit.result.dto.ResultRequest;
import com.vit.result.entity.SemesterResult;
import com.vit.result.service.ResultService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/results")
@CrossOrigin(origins = "*")
public class ResultController {

    private final ResultService service;

    public ResultController(ResultService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SemesterResult createResult(@Valid @RequestBody ResultRequest request) {
        return service.calculateAndSave(request);
    }

    @GetMapping("/{id}")
    public SemesterResult getResult(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping
    public List<SemesterResult> getByRollNo(@RequestParam String rollNo) {
        return service.findByRollNo(rollNo);
    }
}
