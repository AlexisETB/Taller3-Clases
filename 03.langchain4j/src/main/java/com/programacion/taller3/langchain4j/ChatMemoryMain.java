package com.programacion.taller3.langchain4j;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.Result;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

import java.util.Scanner;

@SystemMessage("responde con 5 lineas maximo, de forma concica y clara")
interface MiChat{

    Result <String> chat (String mensaje);
}
public class ChatMemoryMain {
    static void main() {
        var chatModel = OpenAiChatModel.builder()
                .baseUrl(ChatModelMain.BASEURL)
                .apiKey(ChatModelMain.KEY)
                .modelName(ChatModelMain.MODEL)
                .logRequests(true)
                //.logResponses(true)
                .build();
        ChatMemory chatMemory = MessageWindowChatMemory.builder()
                .maxMessages(10)
                .build();

        var chat = AiServices.builder(MiChat.class)
                .chatModel(chatModel)
                .chatMemory(chatMemory)
                .build();

        Scanner scanner = new Scanner(System.in);

        while (true){
            System.out.println("mensaje");
            String mensaje = scanner.nextLine();

            if ("exit".equalsIgnoreCase(mensaje)){
                break;
            }

            Result<String> respuesta = chat.chat(mensaje);

            var texto = "tokens: %s, respuesta%s".formatted(
                    respuesta.tokenUsage(), respuesta.content());

            System.out.println("respuesta " + texto );

        }
    }
}
