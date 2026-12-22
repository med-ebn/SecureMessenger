package ui;

import javafx.beans.property.*;
import javafx.scene.control.*;
import javafx.scene.input.*;
import javafx.scene.layout.*;

public final class AlgorithmBar extends ScrollPane {
    private final HBox row = new HBox();
    private final ToggleGroup group = new ToggleGroup();
    private final ReadOnlyStringWrapper selected = new ReadOnlyStringWrapper("AES-256");

    public AlgorithmBar(java.util.List<String> names) {
        getStyleClass().add("algorithms");
        row.getStyleClass().add("chips");
        setContent(row);
        setHbarPolicy(ScrollBarPolicy.NEVER);
        setVbarPolicy(ScrollBarPolicy.NEVER);
        setPannable(true);
        setFocusTraversable(false);
        setFitToHeight(true);
        for (String name : names) {
            ToggleButton chip = new ToggleButton(name);
            chip.setToggleGroup(group);
            chip.getStyleClass().add("chip");
            chip.setMinWidth(Region.USE_PREF_SIZE);
            chip.setFocusTraversable(true);
            chip.setSelected(name.equals(selected.get()));
            chip.setOnAction(e -> choose(chip));
            chip.focusedProperty().addListener((obs, old, focused) -> {
                if (focused) reveal(chip);
            });
            chip.addEventFilter(KeyEvent.KEY_PRESSED, e -> {
                if (e.getCode()==KeyCode.TAB || e.getCode()==KeyCode.LEFT || e.getCode()==KeyCode.RIGHT) {
                    boolean back = e.isShiftDown() || e.getCode()==KeyCode.LEFT;
                    int next = row.getChildren().indexOf(chip) + (back ? -1 : 1);
                    if (next >= 0 && next < row.getChildren().size()) {
                        row.getChildren().get(next).requestFocus();
                        e.consume();
                    }
                } else if (e.getCode()==KeyCode.ENTER || e.getCode()==KeyCode.SPACE) {
                    choose(chip);
                    e.consume();
                }
            });
            row.getChildren().add(chip);
        }
        addEventFilter(ScrollEvent.SCROLL, e -> {
            double delta = e.getDeltaX()!=0 ? e.getDeltaX() : e.getDeltaY();
            double range = row.getWidth()-getViewportBounds().getWidth();
            if (range>0) setHvalue(Math.max(0,Math.min(1,getHvalue()-delta/range)));
            e.consume();
        });
    }

    private void choose(ToggleButton chip) {
        chip.setSelected(true);
        selected.set(chip.getText());
        reveal(chip);
        System.out.println("Selected: " + selected.get());
    }

    private void reveal(ToggleButton chip) {
        double width = getViewportBounds().getWidth(), range = row.getWidth()-width;
        if (range<=0) return;
        double left = chip.getLayoutX(), right = left+chip.getWidth();
        double offset = getHvalue()*range;
        if (left<offset) setHvalue(left/range);
        else if (right>offset+width) setHvalue((right-width)/range);
    }
    public ReadOnlyStringProperty selectedProperty() { return selected.getReadOnlyProperty(); }
}
