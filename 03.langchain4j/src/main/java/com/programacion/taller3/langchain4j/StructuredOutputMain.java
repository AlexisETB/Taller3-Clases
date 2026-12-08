package com.programacion.taller3.langchain4j;

import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

record Persona(String nombre, int edad, String ciudad, String telefono){

}

interface Extractor {
    @UserMessage("Extrae la informacion de contadto del siguiente texto: {{texto}}")
    Persona extraerInfoContacto(@V("texto") String texto);
}

public class StructuredOutputMain {
    static void main() {
        var chatModel = OpenAiChatModel.builder()
                .baseUrl(ChatModelMain.BASEURL)
                .apiKey(ChatModelMain.KEY)
                .modelName(ChatModelMain.MODEL)
                .logRequests(true)
                //.logResponses(true)
                .build();

        var extractor = AiServices.builder(Extractor.class)
                .chatModel(chatModel)
                .build();

        var persona = extractor.extraerInfoContacto("""
                HOla mi nombre es Alexis Troya. Tengo 22 años y vivo en la ciudad de Quito.
                Puedes contactarme por mi numero de telefono 0960062255 o correo electronico aetroyab@uce.edi.ec
                """);

        System.out.println(persona);
    }
}
