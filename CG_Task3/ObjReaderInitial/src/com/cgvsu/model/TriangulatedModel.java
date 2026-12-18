package com.cgvsu.model;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TriangulatedModel extends Model {
    private final ArrayList<Integer> sourcePolygon;

    public TriangulatedModel(Model source, ArrayList<Polygon> triangles, ArrayList<Integer> sourcePolygon) {
        super(source);
        if (triangles.size() != sourcePolygon.size()) {
            throw new IllegalArgumentException("Каждый треугольник должен иметь ровно один индекс исходного многоугольника");
        }
        this.polygons = triangles;
        this.sourcePolygon = new ArrayList<Integer>(sourcePolygon);
    }
    public int getSourcePolygonIndex(int triangleIndex) {
        return sourcePolygon.get(triangleIndex);
    }
    public List<Integer> getSourcePolygon() {
        return Collections.unmodifiableList(sourcePolygon);
    }
}
