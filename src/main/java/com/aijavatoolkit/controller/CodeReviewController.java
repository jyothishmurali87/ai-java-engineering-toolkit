package com.aijavatoolkit.controller;
import com.aijavatoolkit.model.CodeReviewRequest;
import com.aijavatoolkit.model.CodeReviewResponse;
import com.aijavatoolkit.service.CodeReviewService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/v1/code-review")
public class CodeReviewController {
  private final CodeReviewService service;
  public CodeReviewController(CodeReviewService service) { this.service = service; }
  @PostMapping
  public ResponseEntity<CodeReviewResponse> review(@Valid @RequestBody CodeReviewRequest request) {
    return ResponseEntity.ok(service.review(request));
  }
}
