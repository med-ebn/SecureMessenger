package ui;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import model.ChatMessage;

public final class ChatArea extends ScrollPane {
    private final VBox history = new VBox();
    private final Label preview;

    public ChatArea() {
        history.getStyleClass().add("history");
        setContent(history);
        setFitToWidth(true);
        setHbarPolicy(ScrollBarPolicy.NEVER);
        setVbarPolicy(ScrollBarPolicy.NEVER);
        setPannable(true);
        setFocusTraversable(false);
        setMinHeight(0);
        VBox.setVgrow(this, Priority.ALWAYS);
        append(new ChatMessage("Did the key exchange finish?", false, "", ""));
        preview = append(new ChatMessage("Yes. Meet at the lab on Sunday.", true, "", ""));
    }

    public void updatePreview(String method, String time) {
        preview.setText(method + " · " + time);
    }

    public void add(ChatMessage message) {
        append(message);
        Platform.runLater(() -> {
            history.applyCss();
            layout();
            setVvalue(getVmax());
        });
    }

    private Label append(ChatMessage message) {
        Label bubble = new Label(message.text());
        bubble.setWrapText(true);
        bubble.maxWidthProperty().bind(history.widthProperty().multiply(.8));
        bubble.getStyleClass().addAll("bubble", message.sent() ? "sent" : "received");
        VBox row = new VBox(bubble);
        row.setFillWidth(false);
        row.getStyleClass().add("message");
        row.setAlignment(message.sent() ? Pos.TOP_RIGHT : Pos.TOP_LEFT);
        Label meta = new Label(message.algorithmName() + " · " + message.timeText());
        meta.getStyleClass().add("metadata");
        if (message.sent()) row.getChildren().add(meta);
        history.getChildren().add(row);
        return meta;
    }
}
