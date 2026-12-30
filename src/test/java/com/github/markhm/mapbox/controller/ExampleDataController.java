package com.github.markhm.mapbox.controller;

import com.github.markhm.mapbox.GeoLocation;
import com.github.markhm.mapbox.util.Color;
import tools.jackson.databind.node.ObjectNode;
import mapboxflow.elemental.json.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/data")
public class ExampleDataController extends HttpServlet {
    private int example = 0;

    public ExampleDataController() {

    }

    protected void doGet(HttpServletRequest reqest, HttpServletResponse response)
            throws ServletException, IOException {
        // response.getWriter().println("Hello World!");
        response.getWriter().println(getDataExample());
    }


    private String getDataExample() {
        ObjectNode geometry = GeometryHelper.createGeometry(GeometryHelper.Type.Polygon);

        List<List<Double>> coordinates = new ArrayList<>();

        if (example == 0) {
            coordinates.add(GeoLocation.Bermuda_1_Florida.getCoordList());
            coordinates.add(GeoLocation.Bermuda_2_Bermuda.getCoordList());
            coordinates.add(GeoLocation.Bermuda_3_PuertoRico.getCoordList());
            example = 1;
        } else // example == 1
        {
            coordinates.add(GeoLocation.Amsterdam.getCoordList());
            coordinates.add(GeoLocation.Copenhagen.getCoordList());
            coordinates.add(GeoLocation.Berlin.getCoordList());
            example = 0;
        }

        GeometryHelper.setCoordinates(geometry, coordinates);

        ObjectNode data = DataHelper.createData(DataHelper.Type.single);
        FeatureHelper.createFeature("Feature", PropertiesHelper.createProperties(), geometry);
        data.set("geometry", geometry);

        ObjectNode source = SourceHelper.createSource();
        source.set("data", data);

        return data.toString();
    }

}
