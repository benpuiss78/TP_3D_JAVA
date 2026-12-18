/*
Classe Earth : objet représentant la planète affichée a l'écran
 */
import javafx.animation.AnimationTimer;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Sphere;
import javafx.scene.transform.Rotate;
import java.util.ArrayList;

public class Earth extends Group {
    private Rotate ry; //Objet pour la rotation de la sphere
    private Sphere sph; //Objet sphère
    private ArrayList<Sphere> yellowSphere;
    private PhongMaterial material; //Objet MAterial permettant de fixer l'image sur la sphere



    Earth() {
        ry = new Rotate(0, Rotate.Y_AXIS);
        sph = new Sphere(300); //Création d'une sphere de rayion 300px
        yellowSphere = new ArrayList<Sphere>();
        this.getChildren().add(sph); //Ajout de l'objet sphere au Group
        sph.setTranslateX(0); //On place la sphere au centre de l'écran
        sph.setTranslateY(0);

        //Ajout de l'image sur la sphere :
        material = new PhongMaterial();
        material.setDiffuseMap(new Image("earth_lights_4800.png"));
        sph.setMaterial(material);

        this.getTransforms().add(ry);

        // Timer pour la rotation de la sphère :
        AnimationTimer animationTimer = new AnimationTimer() {
            @Override
            public void handle(long time) {
                ry.setAngle(ry.getAngle() + 0.1); // A chaque execution du timer, on ajoute 0.1 a l'angle Y de la sphere
            }
        };
        animationTimer.start();

    }

    public Sphere getSphere() {
        return sph;
    }


    public Sphere createSphere(Aeroport a, Color color) {
        double lat = Math.toRadians(a.getLatitude());
        double lon = Math.toRadians(a.getLongitude());

        Sphere sphere = new Sphere(2);
        PhongMaterial m = new PhongMaterial();
        m.setDiffuseColor(color);
        sphere.setMaterial(m);

        sphere.setTranslateX( 300 * Math.cos(lat) * Math.sin(lon));
        sphere.setTranslateY(-300 * Math.sin(lat));
        sphere.setTranslateZ(-300 * Math.cos(lat) * Math.cos(lon));
        return sphere;
    }

    public void displayRedSphere(Aeroport a)
    {
        Sphere sphere = createSphere(a, Color.RED);
        this.getChildren().add(sphere);

    }


}
