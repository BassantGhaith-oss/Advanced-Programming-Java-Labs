import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class Main extends Application {
    TextField text = new TextField();
 public static void main (String[] args){
    launch(args);
 }
        public void start(Stage stage){
            VBox rootV =new VBox();
            HBox rootH =new HBox();

        
            Button button1 = new Button("Eve1");
            Button button2 = new Button("Eve2");
            Button button3 = new Button("Eve3");
            Button button4 = new Button("Eve4");

            Label message =new Label("Welcome");

            rootH.getChildren().addAll( button1 , button2 , button3 , button4 );
            rootV.getChildren().addAll(message,text,rootH);

            // lambda way
            button1.setOnAction(e-> text.setText("Hello1"));

            //Anonymous way
            button2.setOnAction(new EventHandler<ActionEvent>(){
                public void handle(ActionEvent e){
                    text.setText("Hello2");
                }
            }
            );

            button3.setOnAction(new Event3Handler());
            button4.setOnAction(new Event4Handler(text));
            stage.setScene(new Scene(rootV,250,80));
            stage.show();
        }
        class Event3Handler implements EventHandler<ActionEvent>{
            public void handle(ActionEvent e){
                text.setText("Hello3");
            }
        }
        
 
}
