package app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import ui.*;
import model.ChatMessage;
import model.EncryptionResult;
import service.CryptoService;
import service.DemoCryptoService;
import java.util.function.Consumer;
import javafx.scene.layout.VBox;

public final class MainApp extends Application {
    @Override
    public void start(Stage stage) {
        VBox column = new VBox();
        column.getStyleClass().add("column");
        HeaderBar header = new HeaderBar();
        AlgorithmBar choices = new AlgorithmBar(DemoCryptoService.names());
        ChatArea chat = new ChatArea();
        UnderTheHoodCard card = new UnderTheHoodCard();
        CryptoService service = new DemoCryptoService();
        Consumer<String> refresh = name -> {
            EncryptionResult result = service.encrypt(DemoCryptoService.SAMPLE, name);
            card.render(result);
            chat.updatePreview(name, result.algorithm().demoTimeText());
        };
        choices.selectedProperty().addListener((obs, old, name) -> refresh.accept(name));
        refresh.accept(choices.selectedProperty().get());
        InputBar input = new InputBar(text ->
                chat.add(new ChatMessage(text, true, choices.selectedProperty().get(), "local demo")));
        VBox bottom = new VBox(card, input);
        bottom.getStyleClass().add("bottom");
        column.getChildren().addAll(header, choices, chat, bottom);
        StackPane content = new StackPane(column);
        content.getStyleClass().add("content-layer");
        StackPane root = new StackPane(new BackgroundPane(), content);
        Scene scene = new Scene(root);
        scene.getStylesheets().add(MainApp.class.getResource("/styles.css").toExternalForm());

        stage.setTitle("Secure Messenger");
        stage.setScene(scene);
        stage.setResizable(true);
        stage.setMinWidth(400);
        stage.setMinHeight(780);
        stage.setWidth(440);
        stage.setHeight(860);
        stage.show();
        System.out.printf("%s | %.0f x %.0f | min %.0f x %.0f | resizable=%b | showing=%b%n",
                stage.getTitle(), stage.getWidth(), stage.getHeight(), stage.getMinWidth(),
                stage.getMinHeight(), stage.isResizable(), stage.isShowing());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
