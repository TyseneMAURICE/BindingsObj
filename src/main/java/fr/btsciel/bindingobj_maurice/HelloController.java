package fr.btsciel.bindingobj_maurice;

import javafx.beans.binding.Bindings;
import javafx.util.StringConverter;
import javafx.fxml.Initializable;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.converter.DoubleStringConverter;

import java.math.BigDecimal;
import java.net.URL;
import java.text.DecimalFormat;
import java.util.ResourceBundle;

public class HelloController implements Initializable {
    public Slider slider_Largeur;
    public Slider slider_Hauteur;
    public TextField largeur;
    public TextField hauteur;
    public TextField perimetre;
    public TextField surface;
    public Rectangle Rectangle;
    RectangleProperty monRectangle =  new RectangleProperty();
    private final double SEUIL_S =5000.0;
    private final double SEUIL =100.0;
    DecimalFormat df1 = new DecimalFormat("#.## m²");

        StringConverter sc = new DoubleStringConverter(){
        @Override
        public String toString(Double value) {
            DecimalFormat df = new DecimalFormat("#.## m");
            return df.format(value);
        }

        @Override
        public Double fromString(String value) {
            value = value.replace(",",".");
            value = value.replace(" m","");
            BigDecimal bd;
            try {
                bd = new BigDecimal(value).setScale(2, BigDecimal.ROUND_HALF_UP);
            }catch (ArithmeticException e){
                bd = new BigDecimal("0");
            }
            return  bd.doubleValue();
        }
    };

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        perimetre.textProperty().bind(monRectangle.perimetreProperty().asString());
        surface.textProperty().bind(monRectangle.surfaceProperty().asString());

        //Bindings bidirectionnel
        Bindings.bindBidirectional(hauteur.textProperty(), monRectangle.hauteurProperty(), sc);
        Bindings.bindBidirectional(largeur.textProperty(), monRectangle.largeurProperty(), sc);

        Bindings.bindBidirectional(slider_Largeur.valueProperty(),monRectangle.largeurProperty());
        Bindings.bindBidirectional(slider_Hauteur.valueProperty(), monRectangle.hauteurProperty());



       //Bindings conditionnel
       surface.backgroundProperty().bind(Bindings.when(monRectangle.surfaceProperty().greaterThan(SEUIL_S))
               .then(new Background(new BackgroundFill(Color.RED,null,null)))
               .otherwise(new Background(new BackgroundFill(Color.AQUA,null,null))));

       slider_Hauteur.visibleProperty().bind(Bindings.when(monRectangle.hauteurProperty().greaterThan(SEUIL))
               .then(false)
               .otherwise(true));

       slider_Largeur.visibleProperty().bind(Bindings.when(monRectangle.largeurProperty().greaterThan(SEUIL))
               .then(false)
               .otherwise(true));

       Rectangle.fillProperty().bind(Bindings.when(monRectangle.surfaceProperty().greaterThan(SEUIL_S))
               .then(Color.RED)
               .otherwise(Color.AQUA));

    }
}