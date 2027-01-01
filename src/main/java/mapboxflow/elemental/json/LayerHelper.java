package mapboxflow.elemental.json;

import tools.jackson.databind.node.JsonNodeFactory;
import tools.jackson.databind.node.ArrayNode;
import tools.jackson.databind.node.ObjectNode;

public class LayerHelper {
    public static ObjectNode createLayer(String id, Type type) {
        ObjectNode layer = JsonNodeFactory.instance.objectNode();
        layer.put("id", id);
        layer.put("type", type.toString());

        ObjectNode layout = JsonNodeFactory.instance.objectNode();

        addLayoutType(layout, type);
        layer.set("layout", layout);

        return layer;
    }

    public static void addLayoutType(ObjectNode layout, Type type) {
        if (type.equals(Type.line)) {
            initiateLine(layout);
        } else if (type.equals(Type.symbol)) {
            initiateSymbol(layout);
        } else if (type.equals(Type.fill)) {
            initiateFill(layout);
        } else {
            throw new RuntimeException("Please Layout for layer type " + type);
        }
    }

    private static void initiateFill(ObjectNode layout) {
        // nothing prescribed
    }


    private static void initiateLine(ObjectNode layout) {
        layout.put("line-join", "round");
        layout.put("line-cap", "round");
    }

    private static void initiateSymbol(ObjectNode layout) {
        ArrayNode iconImageArray = JsonNodeFactory.instance.arrayNode();
        iconImageArray.insert(0, "concat");

        ArrayNode innerIconImageArray = JsonNodeFactory.instance.arrayNode();
        innerIconImageArray.insert(0, "get");
        innerIconImageArray.insert(1, "icon");
        iconImageArray.insert(1, innerIconImageArray);
        iconImageArray.insert(2, "-15");
        layout.set("icon-image", iconImageArray);

        ArrayNode textFieldArray = JsonNodeFactory.instance.arrayNode();
        textFieldArray.insert(0, "get");
        textFieldArray.insert(1, "title");

        layout.set("text-field", textFieldArray);

        ArrayNode textFontArray = JsonNodeFactory.instance.arrayNode();
        textFontArray.insert(0, "Open Sans Semibold");
//            textFontArray.put(1, "Open Sans Semibold");
        // textFontArray.put(1, "Arial Unicode MS Bold");
        layout.set("text-font", textFontArray);
        // put("text-font", "Open Sans Semibold");

        ArrayNode textOffsetArray = JsonNodeFactory.instance.arrayNode();
        textOffsetArray.insert(0, 0);
        textOffsetArray.insert(1, 0.7);
        layout.set("text-offset", textOffsetArray);
        layout.put("text-anchor", "top");
    }

    public static void addFeature(ObjectNode layer, ObjectNode feature) {
        // source
        ObjectNode source = getSource(layer);
        ObjectNode data = (ObjectNode) source.get("data");
        if (data == null) {
            data = DataHelper.createData(DataHelper.Type.collection);
            source.set("data", data);
        }
        DataHelper.addFeature(data, feature);
    }

    public static ObjectNode getSource(ObjectNode layer) {
        ObjectNode source = (ObjectNode) layer.get("source");

        if (source == null) {
            source = SourceHelper.createSource();
            layer.set("source", source);
        }

        return source;
    }

    public enum Type {
        symbol, line, fill, circle, heatmap, raster, hillshade, background; //, fill-extrusion
    }
}
