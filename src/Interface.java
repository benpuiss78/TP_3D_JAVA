import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.PerspectiveCamera;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
public class Interface extends Application {
    private double mousePosY;

    @Override
    public void start(Stage primaryStage) throws Exception{
        primaryStage.setTitle("Hello world");
        Earth earth = new Earth();
        Pane pane = new Pane(earth);
        Scene theScene = new Scene(pane, 1920, 1080,true);


        PerspectiveCamera camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-1800);
        camera.setNearClip(0.1);
        camera.setFarClip(2000.0);
        camera.setFieldOfView(35);
        theScene.setCamera(camera);

        theScene.addEventHandler(MouseEvent.ANY, event -> {
            if (event.getEventType() == MouseEvent.MOUSE_PRESSED) {
                System.out.println("Clicked on : ("+ event.getSceneX()+ ", "+ event.getSceneY()+")");
            }
            if (event.getEventType() == MouseEvent.MOUSE_DRAGGED) {
                double dy = event.getSceneY() - mousePosY;
                double newZ = camera.getTranslateZ() + dy ;

                camera.setTranslateZ(newZ);
                mousePosY = event.getSceneY();
            }
        });

        primaryStage.setScene(theScene);
        primaryStage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
