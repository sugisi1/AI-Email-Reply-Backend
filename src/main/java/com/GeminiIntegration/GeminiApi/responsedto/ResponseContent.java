package com.GeminiIntegration.GeminiApi.responsedto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponseContent {
    List<ResponseParts> parts;
    String role;
}
