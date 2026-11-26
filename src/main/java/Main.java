import zero.ui.Label;
import zero.App;
import zero.ui.Button;
import zero.ui.Column;
import java.util.ArrayList;

public class Main extends App {
    int health=0;
    ArrayList<String> inv = new ArrayList<>();
    Button restartBtn = new Button("Play again");
    Button c1 = new Button("");
    Button c2 = new Button("");
    Label res = new Label("");
    Label stat = new Label("Inventory:"+"\nhealth: 3"+"\n\nWhat Do You Do?");
    Label endRes = new Label("hi");
    Column gameScreen = new Column(20, res,stat,c1,c2);
    Column endScreen = new Column(20, endRes, restartBtn);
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


    public void fin(String endText){
        endRes.setText(endText + "\n\nTHE END");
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
        c1.onClick(() -> a());
        c2.onClick(() -> b());
        show(gameScreen);
    }


    public void a(){
        res.setText(
            "You scoop up the brass lantern. It's heavier than it looks, and the glass is fogged with salt and age.\n"+
            "When you turn it over, you find a name scratched into the base: E. Marrow, Keeper.\n" + //
            "Inside, the wick is dry but intact. A small tin matchbox is wedged behind the oil reservoir. You shake it, and only one match rattles inside.\n" + //
            "The ticking grows louder. Somewhere in the dark, something is counting.\n" + //
            "You kneel and strike the match. The flame flares, and for one breath the whole chamber glows amber.\n"+
            "You see a rusted iron door in the far wall, and carved into the floor beside you, a circle of strange symbols.\n"+
            "Then the match burns your fingertips and you hurry to touch it to the wick.\n" + //
            "The lantern catches. Its light is steady and warm, but the shadows around the symbols seem to lean away from it.");
        c1.setText("Step into the circle of symbols and read them by lantern light");
        c2.setText("Open the rusted iron door");
        stat("Brass lantern (lit)");
        c1.onClick(() -> aa());
        c2.onClick(() -> ab());
    }
    public void b(){
        res.setText(
            "You leave the lantern behind and creep through the dark, one hand on the damp wall. The ticking leads you down a narrow passage where the air smells of salt and old metal.\n" + //
            "At the end is a small round room. In the center stands a tall brass clock, taller than you, its face cracked and its hands frozen at 11:47. But the ticking isn't coming from the clock. It's coming from inside it.\n" + //
            "You press your ear to the wooden case. Tick... tick... tick. Then, faintly, you hear a whisper: \"...the third bell... don't let it ring...\"\n" + //
            "You jump back. A small door in the clock's base swings open on its own, revealing a folded scrap of paper and a tarnished silver key. Behind you, the passage you came through has gone completely black.");
        c1.setText("Step into the circle of symbols and read them by lantern light");
        c2.setText("Open the rusted iron door");
        c1.onClick(() -> ba());
        c2.onClick(() -> bb());
    }
    public void aa(){
        res.setText(
            "You step inside the circle and hold the lantern low. The symbols aren't random. Each one is a tiny drawing of a bell, and there are three rows of them. The first two rows are scratched out with deep, angry gouges. Only the third row is intact.\n" + //
            "The ticking stops. In the silence, the floor beneath the circle hums, and a thin line of light traces itself between the symbols, forming an arrow that points at the rusted iron door.\n" + //
            "Then a voice, dry as paper, speaks from the dark: \"Marrow? Is that you? You're late.\"\n" + //
            "The lantern flame shrinks to a bead. Something is standing just outside its glow.");
        c1.setText("Answer: \"I'm the new keeper.\"");
        c2.setText("Say nothing and hold up the lantern to see what's there");
        //c1.onClick(() -> aaa());
        //c2.onClick(() -> aab());
    }
    public void ab(){
        res.setText(
            "");
        c1.setText("");
        c2.setText("");
        //c1.onClick(() -> aba());
        //c2.onClick(() -> abb());
    }
    
    public void ba(){
        res.setText(
            "");
        c1.setText("");
        c2.setText("");
        //c1.onClick(() -> baa());
        //c2.onClick(() -> bab());
    }
    public void bb(){
        res.setText(
            "");
        c1.setText("");
        c2.setText("");
        //c1.onClick(() -> bba());
        //c2.onClick(() -> bbb());
    }
    public static void main(String[] args) { launch(args); }
}
