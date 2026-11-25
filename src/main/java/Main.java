import zero.ui.Label;
import zero.App;
import zero.ui.Button;
import zero.ui.Column;

public class Main extends App {
    @Override public void settings() { 
        title("game");
        padding(90); 
        size(640, 400);
    }

    public void setup() {
        var response = new Label("Hello, world!");
        Button choice1 = new Button("Choice 1");
        Button choice2 = new Button("Choice 2");
        show(new Column(20,response,choice1,choice2));
        choice1.onClick(() -> response.setText("1"));
        choice2.onClick(() -> response.setText("2"));
    }
    public static void main(String[] args) { launch(args); }
}
