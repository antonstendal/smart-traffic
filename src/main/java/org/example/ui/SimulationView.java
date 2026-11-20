package org.example.ui;

import javafx.scene.canvas.Canvas;
import javafx.scene.layout.StackPane;
import lombok.Setter;

//SimulationView respond to changing size Canvas.
public class SimulationView extends StackPane {

    private final Canvas canvas;
    private Runnable onCanvasResize;

    public SimulationView() {
        this.canvas = new Canvas();

        getChildren().add(canvas);

        canvas.widthProperty().bind(widthProperty());
        canvas.heightProperty().bind(heightProperty());

        canvas.widthProperty().addListener(
                (obs, oldValue, newValue) -> notifyResize());
        canvas.heightProperty().addListener(
                (obs, oldValue, newValue) -> notifyResize());
    }

    private void notifyResize() {
        if (onCanvasResize != null) {
            onCanvasResize.run();
        }
    }

    public void setOnCanvasResize(Runnable callback) {
        this.onCanvasResize = callback;
    }

    public Canvas getCanvas() {
        return canvas;
    }
}
