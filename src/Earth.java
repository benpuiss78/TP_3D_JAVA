import javafx.scene.Group;
import javafx.scene.shape.Sphere;
import javafx.scene.transform.Rotate;

import java.util.ArrayList;

public class Earth extends Group {
    private Rotate ry;
    private Sphere sph;
    private ArrayList<Sphere> yellowSphere;

    Earth() {
        ry = new Rotate();
        sph = new Sphere(300);
        yellowSphere = new ArrayList<Sphere>();
        this.getChildren().add(sph);
        sph.setTranslateX(0);
        sph.setTranslateY(0);
    }

    public Sphere getSphere() {
        return sph;
    }


}
