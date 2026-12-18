package objwriter;

import com.cgvsu.math.Vector2f;
import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;

import java.util.ArrayList;

public class ObjWriter {

    public static String write(Model model) {
        StringBuilder result = new StringBuilder();

        for (Vector3f vertex : model.vertices) {
            result.append("v ")
                    .append(vertex.x).append(" ")
                    .append(vertex.y).append(" ")
                    .append(vertex.z).append("\n");
        }

        for (Vector2f texture : model.textureVertices) {
            result.append("vt ")
                    .append(texture.x).append(" ")
                    .append(texture.y).append("\n");
        }

        for (Vector3f normal : model.normals) {
            result.append("vn ")
                    .append(normal.x).append(" ")
                    .append(normal.y).append(" ")
                    .append(normal.z).append("\n");
        }

        for (Polygon polygon : model.polygons) {
            result.append("f ");

            ArrayList<Integer> vertices = polygon.getVertexIndices();
            ArrayList<Integer> textures = polygon.getTextureVertexIndices();
            ArrayList<Integer> normals = polygon.getNormalIndices();

            for (int i = 0; i < vertices.size(); i++) {
                result.append(vertices.get(i) + 1);

                if (!textures.isEmpty() || !normals.isEmpty()) {
                    result.append("/");

                    if (!textures.isEmpty()) {
                        result.append(textures.get(i) + 1);
                    }

                    if (!normals.isEmpty()) {
                        result.append("/").append(normals.get(i) + 1);
                    }
                }

                result.append(" ");
            }

            result.append("\n");
        }

        return result.toString();
    }
}
