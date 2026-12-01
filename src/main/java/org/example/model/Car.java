package org.example.model;

import javafx.scene.paint.Color;
import lombok.Getter;
import lombok.Setter;
import org.example.util.CarDirection;

@Getter
public class Car {
    @Setter
    private double x;
    @Setter
    private double y;
    private final double width;
    private final double height;
    @Setter
    private CarDirection direction;
    @Setter
    private Color color;

    public Car(double x, double y, double width, double height, CarDirection direction, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.direction = direction;
        this.color = color;
    }
}
