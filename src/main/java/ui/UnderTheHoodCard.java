package ui;

import javafx.css.PseudoClass;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import model.AlgorithmInfo;
import model.EncryptionResult;

public final class UnderTheHoodCard extends VBox {
    private static final PseudoClass WEAK = PseudoClass.getPseudoClass("weak");
    private static final PseudoClass FILLED = PseudoClass.getPseudoClass("filled");
    private final Label badge = label("", "badge");
    private final Label algorithm = label("", "method-name");
    private final Label key = label("", "key");
    private final Label plain = label("", "mono");
    private final Label cipher = label("", "mono");
    private final Label type = label("", "detail");
    private final Label time = label("", "detail");
    private final Region[] segments = new Region[5];

    public UnderTheHoodCard() {
        getStyleClass().add("hood");
        setMinHeight(USE_PREF_SIZE);
        HBox title = bookends(label("Under the hood", "card-title"), badge);
        HBox operation = new HBox(HeaderBar.icon("M6 0 V12 M1 7 L6 12 L11 7","arrow"),
                algorithm, label("· key", "detail"), key);
        operation.getStyleClass().add("operation");
        HBox meter = new HBox();
        meter.getStyleClass().add("meter");
        for (int i=0; i<segments.length; i++) {
            Region segment = new Region();
            segment.getStyleClass().add("segment");
            HBox.setHgrow(segment, Priority.ALWAYS);
            segments[i] = segment;
            meter.getChildren().add(segment);
        }
        getChildren().addAll(title, field("PLAINTEXT",plain),
                operation, field("CIPHERTEXT", cipher), meter, bookends(type, time));
    }

    public void render(EncryptionResult result) {
        plain.setText(result.plaintext());
        AlgorithmInfo info = result.algorithm();
        boolean weak = info.securityLevel()<3;
        pseudoClassStateChanged(WEAK, weak);
        badge.setText(weak ? "Weak" : "Strong");
        badge.setAccessibleText(badge.getText() + ", " + info.securityLevel() + " of 5");
        algorithm.setText(info.name());
        key.setText(info.keyText());
        cipher.setText(info.demoCipherText());
        type.setText(info.type());
        time.setText("Encrypt " + info.demoTimeText());
        for (int i=0; i<segments.length; i++)
            segments[i].pseudoClassStateChanged(FILLED, i<info.securityLevel());
    }

    private static Label label(String text, String style) {
        Label label = new Label(text);
        label.getStyleClass().add(style);
        return label;
    }
    private static HBox bookends(Label a, Label b) {
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox line = new HBox(a, spacer, b);
        line.getStyleClass().add("card-line");
        return line;
    }
    private static VBox field(String name, Label value) {
        Label caption = label(String.join("\u200a", name.split("")), "caption");
        caption.setAccessibleText(name);
        value.setWrapText(true);
        VBox field = new VBox(caption, value);
        field.getStyleClass().add("field");
        return field;
    }
}
