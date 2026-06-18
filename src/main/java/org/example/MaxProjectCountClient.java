package org.example;

public class MaxProjectCountClient {
    private String name;
    private int projectCount;

    public MaxProjectCountClient(String name, int projectCount) {
        this.name = name;
        this.projectCount = projectCount;
    }

    // Цей метод потрібен, щоб красиво вивести результат у консоль
    @Override
    public String toString() {
        return "Client: " + name + " | Projects: " + projectCount;
    }
}