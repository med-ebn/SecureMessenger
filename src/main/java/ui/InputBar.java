package ui;

import java.util.function.Consumer;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public final class InputBar extends HBox {
    public InputBar(Consumer<String> onSend) {
        getStyleClass().add("input-bar");
        TextField field = new TextField();
        field.setPromptText("Type a message...");
        field.setAccessibleText("Type a local demo message");
        HBox.setHgrow(field, Priority.ALWAYS);
        Button send = new Button();
        send.getStyleClass().add("send");
        send.setAccessibleText("Send locally");
        send.setGraphic(HeaderBar.icon("M1 9 L22 1 L14 22 L10 13 Z M10 13 L22 1","send-icon"));
        send.setOnAction(e -> {
            String text = field.getText();
            if (!text.isBlank()) {
                onSend.accept(text);
                field.clear();
            }
            field.requestFocus();
        });
        field.setOnAction(e -> send.fire());
        getChildren().addAll(field, send);
    }
}
