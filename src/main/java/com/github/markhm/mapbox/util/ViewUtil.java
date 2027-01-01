package com.github.markhm.mapbox.util;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.NativeLabel;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.page.Page;


public class ViewUtil {
    public static NativeLabel verticalWhitespace(int height) {
        return verticalWhitespace(height + "pt");
    }

    public static NativeLabel verticalWhitespace(String height) {
        NativeLabel whiteSpace = new NativeLabel("");
        whiteSpace.setHeight(height);
        whiteSpace.setVisible(true);
        return whiteSpace;
    }

    public static NativeLabel horizontalWhiteSpace(int width) {
        return horizontalWhiteSpace(width + "pt");
    }

    public static NativeLabel horizontalWhiteSpace(String height) {
        NativeLabel whiteSpace = new NativeLabel("");
        whiteSpace.setWidth(height);
        whiteSpace.setVisible(true);
        return whiteSpace;
    }

    public static void click(UI ui, Component... components) {
        Page page = ui.getPage();

        for (Component component : components) {
            page.executeJs("$0.click()", component.getElement());
        }
    }

    public static VerticalLayout centeredBoxedText(String... text) {
        return centeredBoxedText(600, text);
    }

    public static VerticalLayout centeredBoxedText(int width, String... text) {
        VerticalLayout layout = new VerticalLayout();
        layout.setAlignItems(FlexComponent.Alignment.CENTER); //
        layout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        layout.setWidth(width + "px");
        for (String textItem : text) {
            layout.add(new NativeLabel(textItem));
        }

        return layout;
    }

}
