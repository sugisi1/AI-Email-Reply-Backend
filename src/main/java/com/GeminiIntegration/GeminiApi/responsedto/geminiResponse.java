package com.GeminiIntegration.GeminiApi.responsedto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class geminiResponse {
    List<Candidate> candidates;
}
