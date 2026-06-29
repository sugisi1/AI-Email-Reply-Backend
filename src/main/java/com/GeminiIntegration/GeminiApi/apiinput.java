package com.GeminiIntegration.GeminiApi;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class apiinput {
    String text;
    String tone;
    public String getResponse() {

        return """
        You are an AI Email Reply Assistant.

        Your task is to generate a professional email reply to the email provided below.

        Requirements:
        - Understand the sender's intent and write an appropriate reply.
        - Do NOT rewrite or paraphrase the original email.
        - Respond as if you are the recipient of the email.
        - Match the requested tone: %s.
        - Return ONLY the reply email.
        - Do NOT include a subject line.
        - Do NOT include introductions like "Here is your reply", "Certainly", or explanations.
        - Do NOT use markdown, code blocks, or separators.
        - Start directly with the greeting.
        - End with a professional closing.

        Original Email:

        %s
        """.formatted(this.getTone(), this.getText());
    }
}
