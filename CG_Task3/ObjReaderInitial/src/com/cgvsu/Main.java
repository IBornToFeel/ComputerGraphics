package com.cgvsu;

import com.cgvsu.model.Model;
import com.cgvsu.objreader.ObjReader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import com.cgvsu.model.TriangulatedModel;
import com.cgvsu.triangulation.Triangulator;
import objwriter.ObjWriter;

public class Main {

    public static void main(String[] args) throws IOException {

        Path fileName = Path.of("C:\\Users\\Андрей\\рабочий стол\\ObjReaderInitial\\src\\3DModels\\CaracalCube\\cube.obj");
        String fileContent = Files.readString(fileName);

        System.out.println("Loading model ...");
        Model model = ObjReader.read(fileContent);

        System.out.println("Vertices: " + model.vertices.size());
        System.out.println("Texture vertices: " + model.textureVertices.size());
        System.out.println("Normals: " + model.normals.size());
        System.out.println("Polygons: " + model.polygons.size());
        System.out.println("До триангуляции: " + model.polygons.size());
        TriangulatedModel triangulated = Triangulator.triangulate(model);
        System.out.println("После триангуляции: " + triangulated.polygons.size());
        Files.writeString(Path.of("triangulated_model.obj"), ObjWriter.write(triangulated));
    }


}
