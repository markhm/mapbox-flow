package com.github.markhm.mapbox.component;

import com.github.markhm.mapbox.util.ViewUtil;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.NativeLabel;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class LayerLegend extends VerticalLayout {
    public LayerLegend() {
        setWidth("200px");
        add(new H3("# serviceopkald"));
        add("(multiplicer med 1000)");
    }

    private NativeLabel getColorBox(String color, double opacity) {
        NativeLabel colorBox = new NativeLabel("️");
        colorBox.getElement().setProperty("innerHTML", "&block;");
        colorBox.setWidth("5px");
        colorBox.setHeight("5px");
        colorBox.getElement().getStyle().set("color", color);
        colorBox.getElement().getStyle().set("color-background", color);
        colorBox.getElement().getStyle().set("opacity", opacity + "");

        colorBox.setVisible(true);

        return colorBox;
    }

    public void addLegendLine(int from, int to, String color, double opacity) {
        HorizontalLayout legendLine = new HorizontalLayout();

        NativeLabel colorBox = getColorBox(color, opacity);

        NativeLabel fromToLabel = new NativeLabel(from / 1000 + " - " + to / 1000);
        legendLine.add(colorBox, ViewUtil.horizontalWhiteSpace(5), fromToLabel);

        add(legendLine);
    }

    public void addLegendLineFrom(int from, String color, double opacity) {
        HorizontalLayout legendLine = new HorizontalLayout();

        NativeLabel colorBox = getColorBox(color, opacity);

        NativeLabel fromToLabel = new NativeLabel(from / 1000 + " - ");
        legendLine.add(colorBox, ViewUtil.horizontalWhiteSpace(5), fromToLabel);

        add(legendLine);
    }

    public void addLegendLineTo(int to, String color, double opacity) {
        HorizontalLayout legendLine = new HorizontalLayout();

        NativeLabel colorBox = getColorBox(color, opacity);

        NativeLabel fromToLabel = new NativeLabel(" - " + to / 1000);
        legendLine.add(colorBox, ViewUtil.horizontalWhiteSpace(5), fromToLabel);

        add(legendLine);
    }


}
