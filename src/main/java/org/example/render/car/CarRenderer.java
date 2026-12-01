package org.example.render.car;

import javafx.scene.canvas.GraphicsContext;
import org.example.model.Car;
import org.example.render.Viewport;

public class CarRenderer {
    private final GraphicsContext gc;
    private final Viewport viewport;

    public CarRenderer(GraphicsContext gc, Viewport viewport) {
        this.gc = gc;
        this.viewport = viewport;
    }

    public void render(Car car) {
        double width;
        double height;
        gc.setFill(car.getColor());
        switch (car.getDirection()) {
            case UP, DOWN -> {
                width = car.getHeight();
                height = car.getWidth();
            }
            default -> {
                width = car.getWidth();
                height = car.getHeight();
            }
        }
        gc.fillRect(viewport.toCanvasX(car.getX()),
                viewport.toCanvasY(car.getY()),
                viewport.toCanvasWidth(width),
                viewport.toCanvasHeight(height));
    }
}


