import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.TextField;

public class Event4Handler implements EventHandler<ActionEvent> {
    TextField field;
    Event4Handler(TextField field){
        this.field=field;
    }
        public void handle(ActionEvent e){
            field.setText("Hello4");
        }
    
    
}
