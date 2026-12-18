package com.cgvsu.triangulation;

public class TriangulationException extends RuntimeException {

    public TriangulationException(String errorMessage) {
        super("Error triangulating" + errorMessage);
    }

    public TriangulationException(String errorMessage, int polygonInd) {
        super("Error triangulating model on polygon" + polygonInd + ". " + errorMessage);
    }
}


