package org.example.render.junction;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import org.example.render.Viewport;
import org.example.util.RG;

public class RoadRenderer {
    private final GraphicsContext gc;
    private final Viewport viewport;

    public RoadRenderer(GraphicsContext gc, Viewport viewport) {
        this.gc = gc;
        this.viewport = viewport;
    }

    public void render() {
        //Horizontal road
        gc.setFill(Color.GRAY);
        gc.fillRect(viewport.toCanvasX(-(viewport.getOffsetX() / viewport.getScale())),
                viewport.toCanvasY(RG.HORIZONTAL_ROAD_Y),
                viewport.toCanvasWidth(viewport.getCanvasRealWidth() / viewport.getScale()),
                viewport.toCanvasHeight(RG.HORIZONTAL_ROAD_HEIGHT));

        //VerticalRoad
        gc.fillRect(viewport.toCanvasX(RG.VERTICAL_ROAD_X),
                viewport.toCanvasY(-(viewport.getOffsetY() / viewport.getScale())),
                viewport.toCanvasWidth(RG.VERTICAL_ROAD_WIDTH),
                viewport.toCanvasHeight(viewport.getCanvasRealHeight() / viewport.getScale()));
    }
}
