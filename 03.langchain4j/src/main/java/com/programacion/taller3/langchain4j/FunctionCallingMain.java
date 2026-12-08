package com.programacion.taller3.langchain4j;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.SystemMessage;

import java.time.LocalDateTime;

//Herramientas
class MisHerramientas {
//    @Tool("Obtiene la hora y fecha actual")
//    String obtenerFechaHora(){
//        return LocalDateTime.now().toString();
//    }

//    @Tool("Calcula el área de un círculo dado su radio")
//    double calcularAreaCirculo (@P("El radio del círculo") double radio){
//            return Math.PI * radio * radio;
//
//    }
}

interface MiAsistente {
    @SystemMessage("""
            Eres un asistente útil.
            Utiliza las herramientas disponibles para responder a las preguntas del usuario
            """)
    String chat(String message);
}
public class FunctionCallingMain {
    static void main() {
        var chatModel = OpenAiChatModel.builder()
                .baseUrl(ChatModelMain.BASEURL)
                .apiKey(ChatModelMain.KEY)
                .modelName(ChatModelMain.MODEL)
                .logRequests(true)
                .logResponses(true)
                .build();

        var asis = AiServices.builder(MiAsistente.class)
                .chatModel(chatModel)
//                .tools(new MisHerramientas())
                .build();

        var respuesta = asis.chat("Calcula el area de un circulo de 5 cm de radio");
        System.out.println(respuesta);

    }
}
