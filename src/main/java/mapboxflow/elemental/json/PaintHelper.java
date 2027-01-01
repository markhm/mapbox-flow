package mapboxflow.elemental.json;

import com.github.markhm.mapbox.util.Color;
import tools.jackson.databind.node.JsonNodeFactory;
import tools.jackson.databind.node.ArrayNode;
import tools.jackson.databind.node.ObjectNode;

public class PaintHelper {
    public static ObjectNode createPaint(Type type) {
        ObjectNode paint = JsonNodeFactory.instance.objectNode();
        // paint.put("type", type.toString());

        return paint;
    }

    public static ObjectNode createPaint(Type type, Color color, int lineWidth) {
        ObjectNode paint = createPaint(type);

        setLineColor(paint, color);
        setLineWidth(paint, lineWidth);

        return paint;
    }

    public static void setLineWidth(ObjectNode paint, int lineWidth) {
        paint.put("line-width", lineWidth);
    }

    public static void setFillOpacity(ObjectNode paint, double fillOpacity) {
        paint.put("fill-opacity", fillOpacity);
    }

    public static void setFillColor(ObjectNode paint, Color color) {
        paint.put("fill-color", color.getHexValue());
    }

    public static void setFillColor(ObjectNode paint, ArrayNode array) {
        paint.set("fill-color", array);
    }

    public static void setLineColor(ObjectNode paint, Color color) {
        paint.put("line-color", color.getHexValue());
    }

    public static void setLineColor(ObjectNode paint, String colorHexValue) {
        paint.put("line-color", colorHexValue);
    }

    public enum Type {
        symbol, line, fill;
    }

}
