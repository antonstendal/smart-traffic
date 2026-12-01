package org.example.render;

import java.util.ArrayList;
import java.util.List;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import org.example.factory.CarFactory;
import org.example.model.Car;
import org.example.render.car.CarRenderer;
import org.example.render.junction.BackgroundRenderer;
import org.example.render.junction.RoadMarkingRenderer;
import org.example.render.junction.RoadRenderer;
import org.example.util.CarDirection;
import org.example.util.RG;

//SceneRenderer respond for render
public class SceneRenderer {

    private final BackgroundRenderer backgroundRenderer;
    private final RoadRenderer roadRenderer;
    private final RoadMarkingRenderer roadMarkingRenderer;
    private final CarRenderer carRenderer;
    private final Viewport viewport;
    private final Canvas canvas;
    private final CarFactory carFactory;
    private final List<Car> cars = new ArrayList<>();

    public SceneRenderer(Canvas canvas) {
        this.canvas = canvas;
        GraphicsContext gc = canvas.getGraphicsContext2D();
        this.viewport = new Viewport(canvas.getWidth(), canvas.getHeight());
        this.roadRenderer = new RoadRenderer(gc, viewport);
        this.backgroundRenderer = new BackgroundRenderer(gc);
        this.roadMarkingRenderer = new RoadMarkingRenderer(gc, viewport);
        this.carRenderer = new CarRenderer(gc, viewport);
        this.carFactory = new CarFactory();
        Car firstCar = carFactory.createCar(
                20,
                RG.HORIZONTAL_ROAD_Y + (RG.HORIZONTAL_ROAD_HEIGHT / 2) + RG.CAR_HEIGHT,
                CarDirection.RIGHT,
                Color.YELLOW
        );
        Car secondCar = carFactory.createCar(
                150,
                RG.HORIZONTAL_ROAD_Y + (RG.HORIZONTAL_ROAD_HEIGHT / 2) + RG.CAR_HEIGHT,
                CarDirection.RIGHT,
                Color.BROWN
        );
        cars.add(firstCar);
        cars.add(secondCar);
    }

    public void render() {
        viewport.updateCanvasSize(canvas.getWidth(), canvas.getHeight());
        backgroundRenderer.render();
        roadRenderer.render();
        roadMarkingRenderer.render();
        for (Car car : cars) {
            carRenderer.render(car);
        }
    }
}
