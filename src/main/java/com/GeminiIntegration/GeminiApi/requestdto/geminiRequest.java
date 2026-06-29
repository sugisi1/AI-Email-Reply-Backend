package com.GeminiIntegration.GeminiApi.requestdto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class geminiRequest {
    List<Content> contents;
}
