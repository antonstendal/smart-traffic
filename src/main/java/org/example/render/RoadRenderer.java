package org.example.render;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class RoadRenderer {
    private final GraphicsContext gc;
    private final Viewport viewport;

    public RoadRenderer(GraphicsContext gc, Viewport viewport) {
        this.gc = gc;
        this.viewport = viewport;
    }

    public void render() {
        gc.setFill(Color.GRAY);
        gc.fillRect(viewport.toCanvasX(-(viewport.getOffsetX()/ viewport.getScale())),
                viewport.toCanvasY(270),
                viewport.toCanvasWidth(viewport.getCanvasRealWidth()/ viewport.getScale()),
                viewport.toCanvasHeight(160));
        gc.fillRect(viewport.toCanvasX(420),
                viewport.toCanvasY(-(viewport.getOffsetY()/ viewport.getScale())),
                viewport.toCanvasWidth(160),
                viewport.toCanvasHeight(viewport.getCanvasRealHeight()/ viewport.getScale()));
    }
}
