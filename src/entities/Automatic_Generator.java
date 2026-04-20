package entities;

import java.util.Random;

public class Automatic_Generator {
    private Random generator = new Random();
    public Automatic_Generator() {
    }

    public Random getGenerator() {
        return generator;
    }

    public void setGenerator(Random generator) {
        this.generator = generator;
    }

    public int generateId() {

        return generator.nextInt(900) + 100;
    }
}