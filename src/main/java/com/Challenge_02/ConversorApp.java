package com.Challenge_02;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConversorApp {
    public static void main(String[] args) throws IOException, InterruptedException {
        Conversor.eleccionUserMenu();
    }

    public static double obtenerTasa(String urlFinal, String monedaObjetivo) throws IOException, InterruptedException {

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlFinal))
                .build();

        HttpResponse<String> respuesta = client.send(request, HttpResponse.BodyHandlers.ofString());


        if (respuesta.statusCode() != 200) {
            System.out.println("Error de Conexión o API. Código HTTP: " + respuesta.statusCode());

            System.out.println("Cuerpo de la Respuesta (posible error HTML/texto): " + respuesta.body());
            return 0.0;
        }
        String jsonResponse = respuesta.body().trim();
        JsonElement elemento;
        try {

            elemento = JsonParser.parseString(jsonResponse);
        } catch (JsonSyntaxException e) {
            System.out.println("\n---Error al Analizar JSON (SyntaxException) ---");
            System.out.println("La respuesta de la API no es un JSON válido o está incompleta.");
            System.out.println("Respuesta Cruda recibida: " + jsonResponse);
            System.out.println("Detalles del Error: " + e.getMessage());
            System.out.println("----------------------------------------------------\n");
            return 0.0;
        }


        JsonObject objectRoot = elemento.getAsJsonObject();


        if (objectRoot.has("result") && !objectRoot.get("result").getAsString().equalsIgnoreCase("success")) {

            if (objectRoot.has("error-type")) {
                System.out.println("Error de API: " + objectRoot.get("error-type").getAsString() + ". Por favor, verifique los códigos de moneda.");
            } else {
                System.out.println("Error de API: Respuesta no exitosa (Revisar los parámetros de la URL).");
            }
            return 0.0;
        }


        JsonObject conversionRates = objectRoot.getAsJsonObject("conversion_rates");

        if (conversionRates != null && conversionRates.has(monedaObjetivo)) {
            return conversionRates.get(monedaObjetivo).getAsDouble();
        } else {
            System.out.println("Error: No se encontró la tasa para la moneda objetivo en la respuesta de la API. Verifique que 'conversion_rates' esté presente o que la API de destino lo use.");
            return 0.0;
        }
    }
}