package mapboxflow.elemental.json;

import tools.jackson.databind.node.JsonNodeFactory;
import tools.jackson.databind.node.ArrayNode;
import tools.jackson.databind.node.ObjectNode;

import java.util.List;

public class GeometryHelper {
    public static ObjectNode createGeometry(Type type) {
        ObjectNode geometry = JsonNodeFactory.instance.objectNode();
        geometry.put("type", type.toString());

        return geometry;
    }

    public static void setCoordinates(ObjectNode geometry, List<List<Double>> coordinatesList) {
        ArrayNode coordinatesListArray = toJsonArray(coordinatesList);

        String type = geometry.get("type").asString();

        if (type.equals(Type.LineString.toString())) {
            geometry.set("coordinates", coordinatesListArray);
        } else if (type.equals(Type.Polygon.toString())) {
            ArrayNode polygonArray = JsonNodeFactory.instance.arrayNode();
            polygonArray.insert(0, coordinatesListArray);

            geometry.set("coordinates", polygonArray);
        }
    }

    public static ArrayNode toJsonArray(List<List<Double>> coordinatesList) {
        ArrayNode coordinatesListArray = JsonNodeFactory.instance.arrayNode();

        if (coordinatesList.size() == 1) {
            List<Double> coordinates = coordinatesList.get(0);
            for (int j = 0; j < coordinates.size(); j++) {
                double coordinateElement = coordinates.get(j);
                coordinatesListArray.insert(j, coordinateElement);
            }
        } else {
            for (int i = 0; i < coordinatesList.size(); i++) {
                ArrayNode coordinatesArray = JsonNodeFactory.instance.arrayNode();
                List<Double> coordinates = coordinatesList.get(i);
                for (int j = 0; j < coordinates.size(); j++) {
                    double coordinateElement = coordinates.get(j);
                    coordinatesArray.insert(j, coordinateElement);
                }
                coordinatesListArray.insert(i, coordinatesArray);
            }
        }

        return coordinatesListArray;
    }


    public enum Type {
        Point, LineString, Polygon
    }
}
