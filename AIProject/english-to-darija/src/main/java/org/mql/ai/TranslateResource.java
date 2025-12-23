package org.mql.ai;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

import java.util.Map;

@Path("/translate")
public class TranslateResource {

    private final Client client;

    public TranslateResource() {

        
        String apiKey = "AIzaSyDYZNePonCx52CL0S4VPNYSufkLOiczup4";  

       
        this.client = Client
                .builder()
                .apiKey(apiKey)
                .build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Map<String, String> translate(Map<String, String> req) {
        String text = req.get("text");
        String targetLanguage = req.getOrDefault("targetLanguage", "Darija");

        try {

            String prompt = """
                    You are a translator specialized in Moroccan Darija.
                    Translate the following English text to %s.
                    Return ONLY the translation without any explanation.
                    
                    Text: %s
                    """.formatted(targetLanguage, text);

         
            GenerateContentResponse response = client.models.generateContent(
                    "gemini-2.5-flash",
                    prompt,
                    null
            );

         
            return Map.of("translation", response.text());

        } catch (Exception e) {
            e.printStackTrace();
            return Map.of("error", "Translation failed: " + e.getMessage());
        }
    }
}