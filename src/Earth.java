/*
Classe Earth : objet représentant la planète affichée a l'écran
 */
import javafx.animation.AnimationTimer;
import javafx.scene.Group;
import javafx.scene.image.Image;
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
        ry = new Rotate();
        sph = new Sphere(300); //Création d'une sphere de rayion 300px
        yellowSphere = new ArrayList<Sphere>();
        this.getChildren().add(sph); //Ajout de l'objet sphere au Group
        sph.setTranslateX(0); //On place la sphere au centre de l'écran
        sph.setTranslateY(0);
        sph.setRotationAxis(Rotate.Y_AXIS); //On fixe l'axe de rotation sur l'axe Y

        //Ajout de l'image sur la sphere :
        material = new PhongMaterial();
        material.setDiffuseMap(new Image("earth_lights_4800.png"));
        sph.setMaterial(material);

        // Timer pour la rotation de la sphère :
        AnimationTimer animationTimer = new AnimationTimer() {
            @Override
            public void handle(long time) {
                ry.setAngle(ry.getAngle()+0.1); // A chaque execution du timer, on ajoute 0.1 a l'angle Y de la sphere
                sph.setRotate(ry.getAngle()); // Rotation de la sphere
            }
        };
        animationTimer.start();

    }

    public Sphere getSphere() {
        return sph;
    }


}
