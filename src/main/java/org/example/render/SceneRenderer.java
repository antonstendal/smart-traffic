package org.example.render;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;

//SceneRenderer respond for render
public class SceneRenderer {

    private final BackgroundRenderer backgroundRenderer;
    private final RoadRenderer roadRenderer;
    private final RoadMarkingRenderer roadMarkingRenderer;
    private final Viewport viewport;
    private final Canvas canvas;

    public SceneRenderer(Canvas canvas) {
        this.canvas = canvas;
        GraphicsContext gc = canvas.getGraphicsContext2D();
        this.viewport = new Viewport(canvas.getWidth(), canvas.getHeight());
        this.roadRenderer = new RoadRenderer(gc, viewport);
        this.backgroundRenderer = new BackgroundRenderer(gc);
        this.roadMarkingRenderer = new RoadMarkingRenderer(gc, viewport);
    }

    public void render() {
        System.out.println("Scale: " + viewport.getScale());
        System.out.println("Offset X: " + viewport.getOffsetX());
        System.out.println("Offset Y: " + viewport.getOffsetY());
        System.out.println("Canvas: " + canvas.getWidth() + " x " + canvas.getHeight());
        viewport.updateCanvasSize(canvas.getWidth(), canvas.getHeight());
        backgroundRenderer.render();
        roadRenderer.render();
        roadMarkingRenderer.render();
    }
}
