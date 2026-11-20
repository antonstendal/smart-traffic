package org.example.ui;

import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.render.SceneRenderer;

import static org.example.util.Size.MAIN_WINDOW_HEIGHT;
import static org.example.util.Size.MAIN_WINDOW_WIDTH;

/// Main window
public class MainWindow {

    private final Stage stage;
    private SimulationView view;
    private SceneRenderer sceneRenderer;

    public MainWindow(Stage stage) {
        this.stage = stage;
        initialize();
    }

    private void initialize() {
        createComponents();
        configureScene();
        configureStage();
    }

    private void createComponents() {
        view = new SimulationView();
        sceneRenderer = new SceneRenderer(view.getCanvas());
        view.setOnCanvasResize(sceneRenderer::render);
    }

    private void configureScene() {
        Scene scene = new Scene(view, MAIN_WINDOW_WIDTH, MAIN_WINDOW_HEIGHT);
        stage.setScene(scene);
    }


    private void configureStage() {
        stage.setTitle("Smart traffic");
        stage.setWidth(MAIN_WINDOW_WIDTH);
        stage.setHeight(MAIN_WINDOW_HEIGHT);
        stage.setResizable(true);
    }

    public void show() {
        stage.show();
    }
}
