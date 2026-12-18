import javafx.application.Application;
import javafx.geometry.Point2D;
import javafx.scene.Group;
import javafx.scene.PerspectiveCamera;
import javafx.scene.Scene;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.PickResult;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
public class Interface extends Application {
    private double mousePosY;

    @Override
    public void start(Stage primaryStage) throws Exception{


        Earth earth = new Earth();
        Group root = new Group(earth);
        Scene theScene = new Scene(root, 1920, 1080, true);
        World w = new World("src/airport.csv");


        PerspectiveCamera camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-1800);
        camera.setNearClip(0.1);
        camera.setFarClip(2000.0);
        camera.setFieldOfView(35);
        theScene.setCamera(camera);

        theScene.addEventHandler(MouseEvent.ANY, event -> {
            if (event.getEventType() == MouseEvent.MOUSE_PRESSED) {
                //System.out.println("Clicked on : ("+ event.getSceneX()+ ", "+ event.getSceneY()+")");
            }
            if (event.getEventType() == MouseEvent.MOUSE_DRAGGED) {
                double dy = event.getSceneY() - mousePosY;
                double newZ = camera.getTranslateZ() + dy ;

                camera.setTranslateZ(newZ);
                mousePosY = event.getSceneY();
            }
            if (event.getButton()== MouseButton.SECONDARY && event.getEventType()==MouseEvent.MOUSE_CLICKED) {
                PickResult pickResult = event.getPickResult();
                if (pickResult.getIntersectedNode() == earth.getSphere()) {
                    Point2D p = pickResult.getIntersectedTexCoord();

                    double latitude  = 180 * (0.5 - p.getY());
                    double longitude = 360 * (p.getX() - 0.5);

                    Aeroport a = w.findNearestAirport(longitude, latitude);
                    System.out.println(a);
                    earth.displayRedSphere(a);
                }
            }
        });

        primaryStage.setScene(theScene);
        primaryStage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
