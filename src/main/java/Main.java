import zero.ui.Label;
import zero.App;
import zero.ui.Button;
import zero.ui.Column;
import java.util.ArrayList;
public class Main extends App {
    int health=0;
    ArrayList<String> inv = new ArrayList<>();
    Story story = new Story(this);
    Button restartBtn = new Button("Play again");
    Label res = new Label("");
    Label f = new Label("");
    Button c1 = new Button("");
    Button c2 = new Button("");
    Label stat = new Label("Inventory:"+"\nhealth: 3"+"\n\nWhat Do You Do?");
    Label endRes = new Label("hi");
    Column gameScreen = new Column(20, res,stat,c1,c2);
    Column endScreen = new Column(20,f,endRes,restartBtn);
    @Override public void settings() { 
        title("THE LANTERN KEEPER'S SECRET");
        padding(70); 
        size(1000, 600);
    }


    public void setup() {
        restartBtn.onClick(() -> restart());
        start();
    }
    public void restart() {
        start();
    }


    public void update(){
        stat.setText("Inventory: "+inv+"\nHealth: " + health + "\n\nWhat Do You Do?");
    }
    public void stat(int health){
        this.health=health;
        update();
    }
    public void stat(String item){
        inv.add(item);
        update();
    }
    public void stat(int health,String item){
        this.health=health;
        inv.add(item);
        update();
    }
    public void remove(int index){
        inv.remove(index);
        update();
    }


    public void fin(){
        endRes.setText("\n\nTHE END");
    show(endScreen);
    }
    public void fin(String str){
        endRes.setText("\n\nTHE END\n"+str);
    show(endScreen);
    }
    public void start(){
        stat(3,"");
        res.setText("You wake up on a cold stone floor. Above you, a cracked ceiling lets in a thin beam of moonlight.\n"+
        "Your head aches, and you can't remember how you got here.\n"+
        "Beside you lies a small brass lantern, unlit.\n"+
        "Somewhere below, you hear the slow drip of water and a faint, rhythmic tick... tick... tick.\n"+
        "You're in the lower chamber of an old lighthouse on a lonely island, and the storm outside is getting worse.");
        c1.setText("Pick up the lantern and look for a way to light it");
        c2.setText("Follow the ticking sound");
        c1.onClick(() -> story.a());
        c2.onClick(() -> story.b());
        show(gameScreen);
    }
    
    public static void main(String[] args) { launch(args); }
}
