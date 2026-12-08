package com.programacion.taller3.langchain4j.utils;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

@SystemMessage("Eres un asistente de programacion que reponde preguntas sobre programacion" +
"y desarrollo de software"+
"Proporciona respuestas , utiles claras y concisas "+
"Responde maximo con un parrafo de 5 lines" +
"adicional un ejemplo d euna linea de programación"+
"Si no sabes la respuesa, 'di No se la respuesta'")
public interface AsistenteProgramacion {
    String responder (String pregunta);

    @UserMessage("""
           Responde la pregunta {{pregunta}}
           SI no sabes la respuesta usa el contexto proporcionado:
           CONTEXTO:
           {{contexto}}
    """)
    String consultar (@V("pregunta") String pregunta, @V("contexto") String contexto);
}
