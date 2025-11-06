package com.example.codereview.controller;

import com.example.codereview.model.ReviewRequest;
import com.example.codereview.model.ReviewResponse;
import com.example.codereview.openai.OpenAIReviewClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CodeReviewController {

    private final OpenAIReviewClient reviewClient;

    public CodeReviewController(OpenAIReviewClient reviewClient) {
        this.reviewClient = reviewClient;
    }

    @PostMapping("/review")
    public ResponseEntity<ReviewResponse> reviewCode(@RequestBody ReviewRequest request) {
        String report = reviewClient.analyzeCode(request.getCode());
        ReviewResponse resp = new ReviewResponse();
        resp.setReport(report);
        return ResponseEntity.ok(resp);
    }
}