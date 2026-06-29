package com.GeminiIntegration.GeminiApi.service;

import com.GeminiIntegration.GeminiApi.requestdto.Content;
import com.GeminiIntegration.GeminiApi.requestdto.Parts;
import com.GeminiIntegration.GeminiApi.requestdto.geminiRequest;
import com.GeminiIntegration.GeminiApi.responsedto.geminiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.reactive.ClientHttpRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserter;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class geminiService {
    @Value("${gemini.api.key}")
    private String key;
    public String getResponse(String text) {
        String url="https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=";
        url=url+key;
        Parts part=new Parts();
        part.setText(text);
        Content cont=new Content();
        cont.setParts(List.of(part));
        geminiRequest req=new geminiRequest();
        req.setContents(List.of(cont));
        geminiResponse response=WebClient.create().post().uri(url).bodyValue(req).retrieve()
                .bodyToMono(geminiResponse.class).block();
        return response.getCandidates().get(0).getContent().getParts().get(0).getText();
    }
}
