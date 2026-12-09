package com.programacion.taller3.langchain4j;

import dev.langchain4j.model.openai.OpenAiChatModel;

public class ChatModelMain {

//    final static String BASEURL= "http://127.0.0.1:8080/";
//
//    final static String key = "123";
//
//    final static String model = "gpt-3.5-turbo";

    final static String BASEURL= "https://api.groq.com/openai/v1";

    //API KEY PRUEBA, TEMPORAL, NO VALIDA ACTUALMENTE
    final static String KEY = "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";

    final static String MODEL = "qwen/qwen3.8-27b";

    static void main() {
        OpenAiChatModel chatModel = OpenAiChatModel.builder()
                .baseUrl(BASEURL)
                .apiKey(KEY)
                .modelName(MODEL)
                .logRequests(true)
                .logResponses(true)
                .build();

        var respuesta = chatModel.chat("Ques es langchain4j?");

        System.out.println(respuesta);
    }
}
