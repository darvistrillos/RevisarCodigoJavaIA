package com.example.codereview.openai;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import com.theokanning.openai.service.OpenAiService;
import com.theokanning.openai.completion.chat.ChatCompletionChoice;
import com.theokanning.openai.completion.chat.ChatCompletionRequest;
import com.theokanning.openai.completion.chat.ChatMessage;

import java.util.List;

@Component
public class OpenAIReviewClient {

    private final OpenAiService openAiService;

    public OpenAIReviewClient(@Value("${OPENAI_API_KEY}") String apiKey) {
        String key = apiKey;
        if (!StringUtils.hasText(key)) {
            // fallback a variable de entorno si no se pasa por propiedades
            key = System.getenv("OPENAI_API_KEY");
        }
        if (!StringUtils.hasText(key)) {
            throw new IllegalStateException("OPENAI_API_KEY no configurada");
        }
        this.openAiService = new OpenAiService(key);
    }

    public String analyzeCode(String code) {
        String prompt = "Eres un experto en Java. Analiza el siguiente fragmento de codigo Java y genera:\n"
                + "1) Lista de problemas o bugs potenciales (con linea aproximada si aplica).\n"
                + "2) Recomendaciones de refactor.\n"
                + "3) Sugerencias de estilo y buenas practicas.\n\n"
                + "Frag: \n" + code + "\n\nResponde en formato marcado (secciones) y breve.";

        ChatMessage message = new ChatMessage("user", prompt);

        ChatCompletionRequest request = ChatCompletionRequest.builder()
                .model("gpt-3.5-turbo")
                .messages(List.of(message))
                .temperature(0.2)
                .maxTokens(800)
                .build();

        List<ChatCompletionChoice> choices = openAiService.createChatCompletion(request).getChoices();
        if (choices == null || choices.isEmpty())
            return "No hubo respuesta";
        return choices.get(0).getMessage().getContent();
    }
}