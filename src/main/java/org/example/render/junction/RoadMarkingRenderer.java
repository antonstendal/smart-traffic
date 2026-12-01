package org.example.render.junction;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import org.example.render.Viewport;
import org.example.util.RG;

import static org.example.util.RG.HORIZONTAL_ROAD_HEIGHT;
import static org.example.util.RG.HORIZONTAL_ROAD_Y;
import static org.example.util.RG.MARKERS_ROAD_HEIGHT;

public class RoadMarkingRenderer {
    private final GraphicsContext gc;
    private final Viewport viewport;

    public RoadMarkingRenderer(GraphicsContext gc, Viewport viewport) {
        this.gc = gc;
        this.viewport = viewport;
    }

    public void render() {
        //First horizontal line
        gc.setFill(Color.WHITE);
        gc.fillRect(
                viewport.toCanvasX(-(viewport.getOffsetX() / viewport.getScale())),
                viewport.toCanvasY(RG.HORIZONTAL_ROAD_Y + (RG.VERTICAL_ROAD_WIDTH / 2)),
                viewport.toCanvasX(RG.VERTICAL_ROAD_X - 10),
                viewport.toCanvasHeight(MARKERS_ROAD_HEIGHT));

        //Second horizontal line
        gc.fillRect(
                viewport.toCanvasX(RG.VERTICAL_ROAD_X + RG.VERTICAL_ROAD_WIDTH + 10),
                viewport.toCanvasY(RG.HORIZONTAL_ROAD_Y + (RG.VERTICAL_ROAD_WIDTH / 2)),
                viewport.toCanvasX(RG.VERTICAL_ROAD_X),
                viewport.toCanvasHeight(MARKERS_ROAD_HEIGHT));

        //First Vertical line
        gc.fillRect(
                viewport.toCanvasX(RG.VERTICAL_ROAD_X + (RG.VERTICAL_ROAD_WIDTH / 2)),
                viewport.toCanvasY(-(viewport.getOffsetY() / viewport.getScale())),
                viewport.toCanvasHeight(MARKERS_ROAD_HEIGHT),
                viewport.toCanvasY(RG.HORIZONTAL_ROAD_Y -10)
        );

        // Second Vertical Line
        gc.fillRect(
                viewport.toCanvasX(RG.VERTICAL_ROAD_X + (RG.VERTICAL_ROAD_WIDTH / 2)),
                viewport.toCanvasY(HORIZONTAL_ROAD_Y + HORIZONTAL_ROAD_HEIGHT + 10),
                viewport.toCanvasHeight(MARKERS_ROAD_HEIGHT),
                viewport.toCanvasY(RG.HORIZONTAL_ROAD_Y -10)
        );
    }
}
