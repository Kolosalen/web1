package ru.velgan.web;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Validator {

    public static boolean validate(int x, float y, float r){
        if (x > 3 || x < -5){
            return false;
        }
        if (y > 3 || y < -5){
            return false;
        }
        if (r < 1 || r > 3){
            return false;
        }
        return true;
    }

    public static boolean check(int x, float y, float r) {

        if (x > 0 && y < 0) {
            return false;
        }
        if (x > 0 && y > 0) {
            if ((x  + y) > r / 2) {
                return false;
            }
        }
        if (x < 0 && y < 0) {
            if ((x * x + y * y) > (r / 2) * (r / 2)) {
                return false;
            }
        }
        if (x < 0 && y > 0) {
            if (x < -r / 2 || y > r) {
                return false;
            }
        }
        return true;
    }
}
