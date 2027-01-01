package mapboxflow.elemental.json;

import tools.jackson.databind.node.JsonNodeFactory;
import tools.jackson.databind.node.ArrayNode;
import tools.jackson.databind.node.ObjectNode;

public class DataHelper {
    public static ObjectNode createData(Type type) {
        ArrayNode features = JsonNodeFactory.instance.arrayNode();

        ObjectNode data = JsonNodeFactory.instance.objectNode();

        if (type.equals(Type.single)) {
            data.put("type", "Feature");
        } else if (type.equals(Type.collection)) {
            data.put("type", "FeatureCollection");
            data.set("features", features);
        }

        return data;
    }

    public static void addGeometry(ObjectNode data, ObjectNode geometry) {
        String type = data.get("type").asString();
        if (type.equals("Feature")) {
            data.set("geometry", geometry);
        } else if (type.equals("FeatureCollection")) {
            throw new RuntimeException("Not supported");
        }
    }

    public static void addFeature(ObjectNode data, ObjectNode feature) {
        String type = data.get("type").asString();
        if (type.equals("Feature")) {
            data.set("geometry", FeatureHelper.getGeometry(feature));
            // data.set("geometry", feature);
        } else if (type.equals("FeatureCollection")) {
            ArrayNode features = (ArrayNode) data.get("features");
            int currentLength = features.size();
            features.insert(currentLength, feature);
        }
    }


    public enum Type {
        single, collection;
    }

}
