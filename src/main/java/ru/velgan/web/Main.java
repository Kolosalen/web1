package ru.velgan.web;

import com.fastcgi.FCGIInterface;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;


public class Main {

    public static void main(String[] args) {
        FCGIInterface fcgi = new FCGIInterface();
        final String ERROR_400 = "400 Bad request";
        final String OK_200 = "200 ok";
        ObjectMapper objectMapper = new ObjectMapper();

        while(fcgi.FCGIaccept() >= 0) {

            String jsonRequest;
            String httpResponse;
            // читаем запрос
            try {
                jsonRequest = readRequestBody();
            } catch (Exception e) {
                httpResponse = Response.httpResponse(ERROR_400, "{\"reason\": \"%s\"}".formatted(e.getMessage()));
                System.out.println(httpResponse);
                continue;
            }
            // json to request но как класс ☆*: .｡. o(≧▽≦)o .｡.:*☆ через библиотеку jackson
            Request request;
            try {
                request = objectMapper.readValue(jsonRequest, Request.class);
            } catch (JsonProcessingException e) {
                httpResponse = Response.httpResponse(ERROR_400, "{\"reason\": \"%s\"}".formatted(e.getMessage()));
                System.out.println(httpResponse);
                continue;
            }

            //обработка реквеста
            Response response;
            String jsonResponse;
            try {
                response = Response.handleRequest(request);
                jsonResponse = objectMapper.writeValueAsString(response);
            } catch (ValidationException | JsonProcessingException e) {
                httpResponse = Response.httpResponse(ERROR_400, "{\"reason\": \"%s\"}".formatted(e.getMessage()));
                System.out.println(httpResponse);
                continue;
            }

            //ответ
            httpResponse = Response.httpResponse(OK_200, jsonResponse);
            System.out.println(httpResponse);
        }

    }

    // магия обработки входа запроса через поток и буффер
    private static String readRequestBody() throws IOException {
        FCGIInterface.request.inStream.fill();
        int contentLength = FCGIInterface.request.inStream.available();
        ByteBuffer buffer = ByteBuffer.allocate(contentLength);
        int readBytes = FCGIInterface.request.inStream.read(buffer.array(), 0, contentLength);
        byte[] requestBodyRaw = new byte[readBytes];
        buffer.get(requestBodyRaw);
        buffer.clear();
        return new String(requestBodyRaw, StandardCharsets.UTF_8);
    }
}