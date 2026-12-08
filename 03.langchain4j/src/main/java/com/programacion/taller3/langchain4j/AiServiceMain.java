package com.programacion.taller3.langchain4j;

import com.programacion.taller3.langchain4j.utils.AsistenteProgramacion;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;

public class AiServiceMain {
    static void main() {
        var chatModel = OpenAiChatModel.builder()
                .baseUrl(ChatModelMain.BASEURL)
                .apiKey(ChatModelMain.KEY)
                .modelName(ChatModelMain.MODEL)
                .logRequests(true)
                //.logResponses(true)
                .build();

        var asistente = AiServices.create(AsistenteProgramacion.class, chatModel);

        var respuesta = asistente.responder("que es langchain4j?");
        System.out.println(respuesta);
        System.out.println("--------------------------");
        String contexto = """
                PAra obtener el titulo se deben cumplir los siguientes requisitos
                1.Aprobar todas las materias del plan de estudios.
                2. Realizar y Aprobar el servicio social
                3. Presentar y aprobar el examen profesional
                """;
        var respuesta2 = asistente.consultar("requisitos para graduarse en UCE", contexto);
        System.out.println(respuesta2);
    }
}
