package ru.velgan.web;

public class Request {
    public int x;
    public float y;
    public float r;

    public Request() {
    }

    public Request(int x, float y, float r) {
        this.r = r;
        this.y = y;
        this.x = x;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public float getY() {
        return y;
    }

    public void setY(float y) {
        this.y = y;
    }

    public float getR() {
        return r;
    }

    public void setR(float r) {
        this.r = r;
    }
    public String toString() {
        return "network.Request{x=" + this.x + ", y=" + this.y + ", r=" + this.r + "}";
    }
}
