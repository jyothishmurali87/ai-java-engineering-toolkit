package com.aijavatoolkit.model;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
public record CodeReviewRequest(
  @NotBlank(message = "Source code is required") @Size(max = 30000, message = "Source code must be 30,000 characters or fewer") String sourceCode,
  @Size(max = 1000, message = "Additional instructions must be 1,000 characters or fewer") String instructions
) {}
