package ui;

import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.shape.SVGPath;

public final class HeaderBar extends VBox {
    public HeaderBar() {
        HBox line = new HBox();
        line.getStyleClass().add("header");
        Label avatar = new Label("B");
        avatar.getStyleClass().add("avatar");
        Label name = new Label("Bob");
        name.getStyleClass().add("name");
        Label address = new Label("192.168.1.20:5050 · encrypted");
        address.getStyleClass().add("address");
        address.setGraphic(icon("M2 5 H10 Q11 5 11 6 V11 Q11 12 10 12 H2 Q1 12 1 11 V6 Q1 5 2 5 Z M3 5 V3 A3 3 0 0 1 9 3 V5 M6 8 V9", "lock"));
        VBox identity = new VBox(name, address);
        HBox.setHgrow(identity, Priority.ALWAYS);
        Button settings = new Button();
        settings.getStyleClass().add("settings");
        settings.setAccessibleText("Demo settings");
        settings.setGraphic(icon("M8 1 H12 L13 3.3 L15 4.4 L17.5 4 L19.5 7.4 L18 9.3 V11 L19.5 13 L17.5 16.4 L15 16 L13 17.2 L12 19.5 H8 L7 17.2 L5 16 L2.5 16.4 L.5 13 L2 11 V9.3 L.5 7.4 L2.5 4 L5 4.4 L7 3.3 Z M13.2 10.2 A3.2 3.2 0 1 1 6.8 10.2 A3.2 3.2 0 1 1 13.2 10.2 Z","gear"));
        Label details = new Label("Local demo · No network or encryption. The address, key descriptions, ciphertext and timings are fixed examples.");
        details.getStyleClass().add("demo-info");
        details.setWrapText(true);
        details.setVisible(false);
        details.managedProperty().bind(details.visibleProperty());
        settings.setOnAction(e -> details.setVisible(!details.isVisible()));
        line.getChildren().addAll(avatar, identity, settings);
        getChildren().addAll(line, details);
    }

    static SVGPath icon(String path, String style) {
        SVGPath svg = new SVGPath();
        svg.setContent(path);
        svg.getStyleClass().addAll("icon", style);
        return svg;
    }
}
