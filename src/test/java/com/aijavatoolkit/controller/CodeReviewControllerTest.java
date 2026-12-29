package com.aijavatoolkit.controller;
import com.aijavatoolkit.model.CodeReviewResponse;
import com.aijavatoolkit.service.CodeReviewService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest(CodeReviewController.class)
@Import(com.aijavatoolkit.exception.ApiExceptionHandler.class)
class CodeReviewControllerTest {
  @Autowired MockMvc mockMvc;
  @MockBean CodeReviewService service;
  @Test void returnsReviewForValidRequest() throws Exception {
    when(service.review(any())).thenReturn(new CodeReviewResponse("No critical issues found.", "test-model", "completed"));
    mockMvc.perform(post("/api/v1/code-review").contentType(MediaType.APPLICATION_JSON)
      .content("{\"sourceCode\":\"class Demo {}\",\"instructions\":\"Check quality\"}"))
      .andExpect(status().isOk()).andExpect(jsonPath("$.review").value("No critical issues found."))
      .andExpect(jsonPath("$.status").value("completed"));
  }
  @Test void rejectsBlankSourceCode() throws Exception {
    mockMvc.perform(post("/api/v1/code-review").contentType(MediaType.APPLICATION_JSON)
      .content("{\"sourceCode\":\" \"}"))
      .andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").exists());
  }
}
