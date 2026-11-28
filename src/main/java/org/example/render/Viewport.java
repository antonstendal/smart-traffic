package org.example.render;

import lombok.Getter;
import org.example.util.Size;

@Getter
public class Viewport {
    private double canvasRealWidth;
    private double canvasRealHeight;

    public Viewport(double canvasWidth, double canvasHeight) {
        this.canvasRealWidth = canvasWidth;
        this.canvasRealHeight = canvasHeight;
    }

    public double toCanvasX(double logicalX) {
        return logicalX * getScale() + getOffsetX();
    }

    public double toCanvasY(double logicalY) {
        return logicalY * getScale() + getOffsetY();
    }

    public double toCanvasWidth(double logicalWidth) {
        return logicalWidth * getScale();
    }

    public double toCanvasHeight(double logicalHeight) {
        return logicalHeight * getScale();
    }

    public void updateCanvasSize(double width, double height) {
        canvasRealWidth = width;
        canvasRealHeight = height;
    }

    public double getScale() {
        if (canvasRealWidth <= 0) {
            return 1.0;
        }
        if (canvasRealHeight <= 0) {
            return 1.0;
        }
        double scaleHeight = canvasRealHeight / Size.LOGICAL_SCENE_HEIGHT;
        double scaleWidth = canvasRealWidth / Size.LOGICAL_SCENE_WIDTH;
        return Math.min(scaleWidth, scaleHeight);
    }

    public double getOffsetX() {
        return (canvasRealWidth - (Size.LOGICAL_SCENE_WIDTH * getScale())) / 2.0;
    }

    public double getOffsetY() {
        return (canvasRealHeight - (Size.LOGICAL_SCENE_HEIGHT * getScale())) / 2.0;
    }
}
