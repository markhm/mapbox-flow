package mapboxflow.elemental.json;

import tools.jackson.databind.node.JsonNodeFactory;
import tools.jackson.databind.node.ObjectNode;

public class PropertiesHelper {
    public static ObjectNode createProperties(String id, String title, String icon) {
        ObjectNode properties = JsonNodeFactory.instance.objectNode();

        properties.put("id", id);
        properties.put("title", title);
        properties.put("icon", icon);

        return properties;
    }

    public static ObjectNode createProperties() {
        ObjectNode properties = JsonNodeFactory.instance.objectNode();
        return properties;
    }
}
