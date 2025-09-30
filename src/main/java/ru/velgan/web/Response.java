package ru.velgan.web;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;

import static ru.velgan.web.Validator.check;
import static ru.velgan.web.Validator.validate;

public class Response {
    public double x;
    public double y;
    public double r;
    public boolean result;
    public String currentTime;
    public float execTime;

    public Response(double x, double y, double r) {
        this.x = x;
        this.y = y;
        this.r = r;
    }

    public static Response handleRequest(Request request) throws ValidationException{
        Response response = new Response(request.x, request.y, request.r);
        if(!validate(request.x, request.y, request.r)){
            throw new ValidationException("Validation error");
        }
        response.currentTime = String.valueOf(LocalDateTime.now());
        var startTime = Instant.now();
        response.result = check(request.x, request.y, request.r);
        var endTime = Instant.now();
        response.execTime = (float) Duration.between(startTime, endTime).toNanos() / 1_000_000_000;
        return response;
    }

    public String toString() {
        return "network.Response{x=" + this.x + ", y=" + this.y + ", r=" + this.r + ", result=" + this.result + ", currentTime=" + this.currentTime + ", execTime=" + this.execTime + "}";
    }

    public static String httpResponse(String state, String msgBody) {
        return "HTTP/1.1 %s\nContent-Type: application/json\n\n%s\n".formatted(state, msgBody);
    }
}
