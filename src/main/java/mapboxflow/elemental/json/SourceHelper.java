package mapboxflow.elemental.json;

import tools.jackson.databind.node.JsonNodeFactory;
import tools.jackson.databind.node.ObjectNode;

public class SourceHelper {
    public static ObjectNode createSource() {
        ObjectNode source = JsonNodeFactory.instance.objectNode();
        source.put("type", "geojson");

        return source;
    }

    public void setType(ObjectNode source, String type) {
        source.put("type", type);
    }

    public void setId(ObjectNode source, String id) {
        source.put("id", id);
    }

    public String getId(ObjectNode source) {
        return source.get("id").asString();
    }


    public void setData(ObjectNode source, ObjectNode data) {
        source.set("data", data);
    }

    public ObjectNode getData(ObjectNode source) {
        return (ObjectNode) source.get("data");
    }
}
