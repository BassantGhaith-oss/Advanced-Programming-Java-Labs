import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;

public class Main extends Application{
    public static void main(String[] args){
        launch(args);
    }
   public void start(Stage stage){
        Pane pane = new Pane();
        pane.setOnMouseEntered(e ->{
        Circle c = new Circle( Math.random() * pane.getWidth() , Math.random() * pane.getHeight() , 10 + 20 * Math.random() );
        Color color = Color.color( Math.random() , Math.random() , Math.random() );
        c.setFill(color);
        pane.getChildren().add(c);
        });
        
        stage.setTitle("Circles game");
        stage.setScene(new Scene(pane, 300, 200));
        stage.show();
    }
}
