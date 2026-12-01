package org.example.factory;

import javafx.scene.paint.Color;
import org.example.model.Car;
import org.example.util.CarDirection;
import org.example.util.RG;

public class CarFactory {

    public Car createCar(double x, double y, CarDirection direction, Color color) {
        return new Car(
                x,
                y,
                RG.CAR_WIDTH,
                RG.CAR_HEIGHT,
                direction,
                color
        );
    }
}
