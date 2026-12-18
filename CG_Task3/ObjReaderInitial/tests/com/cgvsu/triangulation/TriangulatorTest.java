package com.cgvsu.triangulation;

import com.cgvsu.math.Vector2f;
import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;
import com.cgvsu.model.TriangulatedModel;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

class TriangulatorTest {


    private static ArrayList<Integer> list(int... values) {
        ArrayList<Integer> result = new ArrayList<>();
        for (int v : values) {
            result.add(v);
        }
        return result;
    }

    private static Polygon polygon(ArrayList<Integer> vertices, ArrayList<Integer> texture, ArrayList<Integer> normals) {
        Polygon polygon = new Polygon();
        polygon.setVertexIndices(vertices);
        if (texture != null) {
            polygon.setTextureVertexIndices(texture);
        }
        if (normals != null) {
            polygon.setNormalIndices(normals);
        }
        return polygon;
    }

    private static Model modelWithData(int vertexCount, int textureCount, int normalCount) {
        Model model = new Model();
        for (int i = 0; i < vertexCount; ++i) {
            model.vertices.add(new Vector3f(i, i, i));
        }
        for (int i = 0; i < textureCount; ++i) {
            model.textureVertices.add(new Vector2f(i, i));
        }
        for (int i = 0; i < normalCount; ++i) {
            model.normals.add(new Vector3f(0, 0, 1));
        }
        return model;
    }

    private static void assertTriangle(Polygon triangle, int a, int b, int c) {
        Assertions.assertEquals(list(a, b, c), triangle.getVertexIndices());
    }

    @Test
    public void TriangleStay() {
        Polygon source = polygon(list(4, 5, 6), null, null);
        ArrayList<Polygon> result = Triangulator.triangulatePolygon(source, 0);

        Assertions.assertEquals(1, result.size());
        assertTriangle(result.get(0), 4, 5, 6);
    }

    @Test
    public void testTwoTriangles() {
        Polygon source = polygon(list(0, 1, 2, 3), null, null);
        ArrayList<Polygon> result = Triangulator.triangulatePolygon(source, 0);

        Assertions.assertEquals(2, result.size());
        assertTriangle(result.get(0), 0, 1, 2);
        assertTriangle(result.get(1), 0, 2, 3);
    }

    @Test
    public void testThreeTriangles() {
        Polygon source = polygon(list(10, 11, 12, 13, 14), null, null);
        ArrayList<Polygon> result = Triangulator.triangulatePolygon(source, 0);

        Assertions.assertEquals(3, result.size());
        assertTriangle(result.get(0), 10, 11, 12);
        assertTriangle(result.get(1), 10, 12, 13);
        assertTriangle(result.get(2), 10, 13, 14);
    }

    @Test
    public void testTextureAndNormal() {
        Polygon source = polygon(list(0, 1, 2, 3), list(10, 11, 12, 13), list(20, 21, 22, 23));
        ArrayList<Polygon> result = Triangulator.triangulatePolygon(source, 0);

        Assertions.assertEquals(list(10, 11, 12), result.get(0).getTextureVertexIndices());
        Assertions.assertEquals(list(10, 12, 13), result.get(1).getTextureVertexIndices());
        Assertions.assertEquals(list(20, 21, 22), result.get(0).getNormalIndices());
        Assertions.assertEquals(list(20, 22, 23), result.get(1).getNormalIndices());
    }

    @Test
    public void testNotModified() {
        Polygon source = polygon(list(0, 1, 2, 3), list(0, 1, 2, 3), list(0, 1, 2, 3));
        Triangulator.triangulatePolygon(source, 0);

        Assertions.assertEquals(list(0, 1, 2, 3), source.getVertexIndices());
        Assertions.assertEquals(list(0, 1, 2, 3), source.getTextureVertexIndices());
        Assertions.assertEquals(list(0, 1, 2, 3), source.getNormalIndices());
    }

    @Test
    public void testNullModel() {
        TriangulationException exception = Assertions.assertThrows(TriangulationException.class,
                () -> Triangulator.triangulate(null));
        Assertions.assertEquals("Ошибка null вместо модели", exception.getMessage());
    }

    @Test
    public void testEmptyModel() {
        TriangulatedModel result = Triangulator.triangulate(new Model());

        Assertions.assertTrue(result.vertices.isEmpty());
        Assertions.assertTrue(result.polygons.isEmpty());
        Assertions.assertTrue(result.getSourcePolygon().isEmpty());
    }

    @Test
    public void testOutOfRange() {
        Model model = modelWithData(3, 0, 0);
        model.polygons.add(polygon(list(0, 1, 2), null, null));
        model.polygons.add(polygon(list(0, 1, 3), null, null)); // вершины с индексом 3 нет

        TriangulationException exception = Assertions.assertThrows(TriangulationException.class,
                () -> Triangulator.triangulate(model));
        Assertions.assertEquals(
                "Ошибка при триангуляции модели на многоугольнике: 1. Индекс вершины 3 выходит за пределы диапазона [0, 3)",
                exception.getMessage());
    }
}


