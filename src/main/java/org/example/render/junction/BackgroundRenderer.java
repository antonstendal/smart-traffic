package org.example.render.junction;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class BackgroundRenderer {

    private final GraphicsContext gc;

    public BackgroundRenderer(GraphicsContext gc) {
        this.gc = gc;
    }

    public void render() {
        gc.setFill(Color.GREEN);
        gc.fillRect(0, 0, gc.getCanvas().getWidth(), gc.getCanvas().getHeight());
    }
}
