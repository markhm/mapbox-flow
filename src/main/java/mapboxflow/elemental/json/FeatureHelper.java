package mapboxflow.elemental.json;

import com.github.markhm.mapbox.GeoLocation;
import tools.jackson.databind.node.JsonNodeFactory;
import tools.jackson.databind.node.ObjectNode;

import java.util.ArrayList;
import java.util.List;

public class FeatureHelper {
    public static ObjectNode createFeature(String type, ObjectNode properties) {
        ObjectNode feature = JsonNodeFactory.instance.objectNode();

        feature.put("type", type);
        feature.set("properties", properties);

        return feature;
    }

    public static ObjectNode createFeature(String type, ObjectNode properties, GeoLocation geoLocation) {
        ObjectNode feature = createFeature(type, properties);

        List<Double> coordinates = geoLocation.getCoordList();
        List<List<Double>> coordinatesList = new ArrayList();
        coordinatesList.add(coordinates);

        ObjectNode geoLocationObject = JsonNodeFactory.instance.objectNode();
        geoLocationObject.put("type", "Point");
        geoLocationObject.set("coordinates", GeometryHelper.toJsonArray(coordinatesList));

        feature.set("geometry", geoLocationObject);

        return feature;
    }

    public static ObjectNode createFeature(String type, ObjectNode properties, ObjectNode geometry) {
        ObjectNode feature = createFeature(type, properties);

        feature.set("geometry", geometry);
        return feature;
    }

    public static ObjectNode getGeometry(ObjectNode feature) {
        return (ObjectNode) feature.get("geometry");
    }


}
