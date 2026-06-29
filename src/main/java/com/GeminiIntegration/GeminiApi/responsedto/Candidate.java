package com.GeminiIntegration.GeminiApi.responsedto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@Data
@AllArgsConstructor
public class Candidate {
    ResponseContent content;
    String finishReason;
    int index;
}
