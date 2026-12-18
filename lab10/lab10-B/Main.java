import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;
import javafx.scene.input.KeyCode;
import javafx.scene.Node;


public class Main extends Application{
    public static void main(String[] args){
        launch(args);
    }

   public void start(Stage stage){

        Pane pane = new Pane();

        Scene scene = new Scene(pane, 300, 200);


        pane.setOnMouseEntered(e1 ->{

        double r = 10 + 20 * Math.random();

         Color color = Color.color( Math.random() , Math.random() , Math.random() );
        
        Circle c = new Circle( r + Math.random() * ( pane.getWidth() - r * 2 ) , r + Math.random() * ( pane.getHeight() - r * 2 ) , r );
        
        c.setFill(color);
        c.setStroke(Color.BLACK);   
        
        pane.getChildren().add(c);

        c.setOnMouseDragged(e2 ->{
            c.setCenterX(e2.getX());
            c.setCenterY(e2.getY());
        });

        scene.setOnKeyPressed(e3-> {
            
            if(e3.getCode() == KeyCode.UP){
                for(Node node : pane.getChildren()){
                    Circle circle = (Circle) node;
                    circle.setCenterY(circle.getCenterY() - 10);
                }
            }
            
            if(e3.getCode() == KeyCode.DOWN){
                
                for(Node node : pane.getChildren()){
                    Circle circle = (Circle) node;
                    circle.setCenterY(circle.getCenterY() + 10);
                }
                
            }
            
            if(e3.getCode() == KeyCode.RIGHT){
                
                for(Node node : pane.getChildren()){
                    Circle circle = (Circle) node;
                    circle.setCenterX(circle.getCenterX() + 10);
                }
                
            }
            
            if(e3.getCode() == KeyCode.LEFT){
                
                for(Node node : pane.getChildren()){
                    Circle circle = (Circle) node;
                    circle.setCenterX(circle.getCenterX() - 10);
                }
                
            }
            
        });

        });
        
        stage.setTitle("Circles game");
        stage.setScene(scene);
        stage.show();
    }
}
