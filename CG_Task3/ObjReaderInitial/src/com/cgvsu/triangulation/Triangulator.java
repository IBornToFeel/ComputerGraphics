package com.cgvsu.triangulation;

import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;
import com.cgvsu.model.TriangulatedModel;

import java.util.ArrayList;

public class Triangulator {

    public static TriangulatedModel triangulate(final Model model) {
        if (model == null) {
            throw new TriangulationException("моделька пустая");
        }

        ArrayList<Polygon> triangles = new ArrayList<Polygon>();
        ArrayList<Integer> sourcePolygonIndices = new ArrayList<Integer>();

        for (int polygonInd = 0; polygonInd < model.polygons.size(); ++polygonInd) {
            final Polygon polygon = model.polygons.get(polygonInd);

            for (Polygon triangle : triangulatePolygon(polygon, polygonInd)) {
                triangles.add(triangle);
                sourcePolygonIndices.add(polygonInd);
            }
        }

        return new TriangulatedModel(model, triangles, sourcePolygonIndices);
    }

    public static ArrayList<Polygon> triangulatePolygon(final Polygon polygon, int polygonInd) {
        if (polygon == null) {
            throw new TriangulationException("полигона нет", polygonInd);
        }

        final ArrayList<Integer> vertexIndices = polygon.getVertexIndices();
        final ArrayList<Integer> textureIndices = polygon.getTextureVertexIndices();
        final ArrayList<Integer> normalIndices = polygon.getNormalIndices();
        final int n = vertexIndices.size();

        if (n < 3) {
            throw new TriangulationException("У полигона " + n + " вершин требуется как минимум 3", polygonInd);
        }

        if (!textureIndices.isEmpty() && textureIndices.size() != n) {
            throw new TriangulationException("У полигона " + n + " вершин но "
                    + textureIndices.size() + " текстурных вершин", polygonInd);
        }
        if (!normalIndices.isEmpty() && normalIndices.size() != n) {
            throw new TriangulationException("у полигона" + n + " вершин но "
                    + normalIndices.size() + " нормалей.", polygonInd);
        }

        final ArrayList<Polygon> result = new ArrayList<Polygon>(n - 2);
        for (int i = 1; i < n - 1; ++i) {
            result.add(makeTriangle(vertexIndices, textureIndices, normalIndices, i));
        }
        return result;
    }

    private static Polygon makeTriangle(
            ArrayList<Integer> vertexIndices,
            ArrayList<Integer> textureIndices,
            ArrayList<Integer> normalIndices,
            int i) {
        final Polygon triangle = new Polygon();
        triangle.setVertexIndices(fan(vertexIndices, i));
        if (!textureIndices.isEmpty()) {
            triangle.setTextureVertexIndices(fan(textureIndices, i));
        }
        if (!normalIndices.isEmpty()) {
            triangle.setNormalIndices(fan(normalIndices, i));
        }
        return triangle;
    }

    private static ArrayList<Integer> fan(ArrayList<Integer> indices, int i) {
        final ArrayList<Integer> result = new ArrayList<Integer>(3);
        result.add(indices.get(0));
        result.add(indices.get(i));
        result.add(indices.get(i + 1));
        return result;
    }


}

