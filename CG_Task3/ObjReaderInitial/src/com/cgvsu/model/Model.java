package com.cgvsu.model;
import com.cgvsu.math.Vector2f;
import com.cgvsu.math.Vector3f;

import java.util.*;

public class Model {

    public ArrayList<Vector3f> vertices = new ArrayList<Vector3f>();
    public ArrayList<Vector2f> textureVertices = new ArrayList<Vector2f>();
    public ArrayList<Vector3f> normals = new ArrayList<Vector3f>();
    public ArrayList<Polygon> polygons = new ArrayList<Polygon>();

    public Model(){
    }

    public Model(Model other){
        this.vertices = new ArrayList<Vector3f>(other.vertices);
        this.textureVertices = new ArrayList<Vector2f>(other.textureVertices);
        this.normals = new ArrayList<Vector3f>(other.normals);
        this.polygons = new ArrayList<Polygon>(other.polygons);
    }
}
