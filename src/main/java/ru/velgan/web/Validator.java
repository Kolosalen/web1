package ru.velgan.web;

public class Validator {
    private int x;
    private float y;
    private float r;
    public Validator(String query) throws ValidationException{
        if (query == null || query.isEmpty()){
            throw new ValidationException("Empty query");
        }
    }
    public boolean validate(){

        return true;
    }

    public boolean validateAndCheck() {
        if(!validate()){
            return false;
        }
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
