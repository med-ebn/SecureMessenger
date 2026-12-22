package ui;

import java.util.List;
import javafx.css.*;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;

public final class BackgroundPane extends Pane {
    private static final double STEP = 22, R = 1.2;
    private static final StyleablePropertyFactory<BackgroundPane> CSS =
            new StyleablePropertyFactory<>(Pane.getClassCssMetaData());
    private static final CssMetaData<BackgroundPane, Paint> DOT =
            CSS.createPaintCssMetaData("-dot-color", pane -> pane.dotColor);
    private final StyleableObjectProperty<Paint> dotColor =
            new SimpleStyleableObjectProperty<>(DOT, this, "dotColor");
    private final Canvas grid = new Canvas();

    public BackgroundPane() {
        getStyleClass().add("backdrop");
        setMouseTransparent(true);
        grid.setManaged(false);
        getChildren().add(grid);
        circle("top-disc",     .92, .06, 150);
        circle("left-disc",    .05, .60, 120);
        circle("bottom-disc",  .87, .98, 170);
        circle("top-ring",     .92, .06, 95);
        circle("left-ring",    .05, .60, 75);
        dotColor.addListener(observable -> requestLayout());
    }

    private void circle(String style, double x, double y, double radius) {
        Circle shape = new Circle(radius);
        shape.setManaged(false);
        shape.getStyleClass().add(style);
        shape.centerXProperty().bind(widthProperty().multiply(x));
        shape.centerYProperty().bind(heightProperty().multiply(y));
        getChildren().add(shape);
    }

    @Override
    protected void layoutChildren() {
        double w = getWidth(), h = getHeight();
        grid.setWidth(w);
        grid.setHeight(h);
        var g = grid.getGraphicsContext2D();
        g.clearRect(0, 0, w, h);
        if (dotColor.get() == null) return;
        g.setFill(dotColor.get());
        for (double y = STEP / 2; y < h; y += STEP)
            for (double x = STEP / 2; x < w; x += STEP)
                g.fillOval(x - R, y - R, 2 * R, 2 * R);
    }

    @Override
    public List<CssMetaData<? extends Styleable, ?>> getCssMetaData() {
        return CSS.getCssMetaData();
    }
}
