public class Story {
    Main g;
    public Story(Main g){
        this.g=g;
    }

        public void a(){
        g.res.setText(
            "You scoop up the brass lantern. It's heavier than it looks, and the glass is fogged with salt and age.\n"+
            "When you turn it over, you find a name scratched into the base: E. Marrow, Keeper.\n" + //
            "Inside, the wick is dry but intact. A small tin matchbox is wedged behind the oil reservoir. You shake it, and only one match rattles inside.\n" + //
            "The ticking grows louder. Somewhere in the dark, something is counting.\n" + //
            "You kneel and strike the match. The flame flares, and for one breath the whole chamber glows amber.\n"+
            "You see a rusted iron door in the far wall, and carved into the floor beside you, a circle of strange symbols.\n"+
            "Then the match burns your fingertips and you hurry to touch it to the wick.\n" + //
            "The lantern catches. Its light is steady and warm, but the shadows around the symbols seem to lean away from it.");
        g.c1.setText("Step into the circle of symbols and read them by lantern light");
        g.c2.setText("Open the rusted iron door");
        g.stat("Brass lantern (lit)");
        g.c1.onClick(() -> aa());
        g.c2.onClick(() -> ab());
    }

    public void b(){
        g.res.setText(
            "You leave the lantern behind and creep through the dark, one hand on the damp wall. The ticking leads you down a narrow passage where the air smells of salt and old metal.\n" + //
            "At the end is a small round room. In the center stands a tall brass clock, taller than you, its face cracked and its hands frozen at 11:47. But the ticking isn't coming from the clock. It's coming from inside it.\n" + //
            "You press your ear to the wooden case. Tick... tick... tick. Then, faintly, you hear a whisper: \"...the third bell... don't let it ring...\"\n" + //
            "You jump back. A small door in the clock's base swings open on its own, revealing a folded scrap of paper and a tarnished silver key. Behind you, the passage you came through has gone completely black.");
        g.c1.setText("Step into the circle of symbols and read them by lantern light");
        g.c2.setText("Open the rusted iron door");
        g.c1.onClick(() -> ba());
        g.c2.onClick(() -> bb());
    }

    public void aa(){
        g.res.setText(
            "You step inside the circle and hold the lantern low. The symbols aren't random. Each one is a tiny drawing of a bell, and there are three rows of them. The first two rows are scratched out with deep, angry gouges. Only the third row is intact.\n" + //
            "The ticking stops. In the silence, the floor beneath the circle hums, and a thin line of light traces itself between the symbols, forming an arrow that points at the rusted iron door.\n" + //
            "Then a voice, dry as paper, speaks from the dark: \"Marrow? Is that you? You're late.\"\n" + //
            "The lantern flame shrinks to a bead. Something is standing just outside its glow.");
        g.c1.setText("Answer: \"I'm the new keeper.\"");
        g.c2.setText("Say nothing and hold up the lantern to see what's there");
        g.c1.onClick(() -> aaa());
        g.c2.onClick(() -> aab());
    }
    public void ab(){
        g.res.setText(
            "The door shrieks on its hinges and gives way. Beyond it, a flooded cellar stretches into the dark, the black water perfectly still. Your lantern lights a narrow stone walkway running across it.\n" + //
                                "Halfway along the walkway, a leather-bound logbook sits on a pedestal, its pages dry despite the damp. On the far side, a second door stands ajar, with a faint blue glow leaking out.\n" + //
                                "You take two steps forward and the water ripples. Something large turns over just beneath the surface. The ticking is coming from under the water now.\n" + //
                                "The lantern flickers, as if it can feel it too.");
        g.c1.setText("Hurry to the logbook and read it");
        g.c2.setText("Rush past it to the glowing door");
        g.c1.onClick(() -> aba());
        g.c2.onClick(() -> abb());
    }
    
    public void ba(){
        g.res.setText(
            "You grab the silver key and unfold the paper. The handwriting is shaky: \"Whoever finds this: the lamp room is sealed. The key fits, but only when the clock reads 11:47. I have stopped the hands to keep the third bell from ringing. If they move again, I cannot protect you.\"\n" + //
                                "Below the note is a rough sketch of the lighthouse, with an X marked on the lamp room at the very top.\n" + //
                                "As you finish reading, the clock gives a single, deep TOLL. The sound rattles your teeth. The hands twitch, moving one minute closer to midnight.\n" + //
                                "11:48.\n" + //
                                "The lights in the passage behind you flicker back on, but the walls are different now. The door at the end is open, and a cold wind is pouring through it.");
        g.c1.setText("Run through the open door toward the staircase");
        g.c2.setText("Try to turn the clock hands back to 11:47");
        g.stat("Silver key");
        g.stat("Marrow's note");
        g.stat(2);
        g.c1.onClick(() -> baa());
        g.c2.onClick(() -> bab());
    }
    public void bb(){
        g.res.setText(
            "You lift the latch and the glass swings open. The hands are brass and heavy, frozen at 11:47. Behind the dial, you see the real mechanism: gears, springs, and in the center a small bell no bigger than your fist, wrapped in rags and bound with wire.\n" + //
                                "The whisper comes again, much closer: \"...please... don't unwrap it...\"\n" + //
                                "There's a thin gap behind the bell, and in it something glints. Another key, smaller than the silver one, hangs on a hook. To reach it, you'd have to put your hand right next to the bound bell.\n" + //
                                "The rags have begun to loosen on their own.");
        g.c1.setText("Reach in carefully for the small key");
        g.c2.setText("Re-tie the rags and fasten the wire tighter");
        g.c1.onClick(() -> bba());
        g.c2.onClick(() -> bbb());
    }
    public void aaa(){
        g.res.setText(
            "\"I'm the new keeper,\" you say, and your voice shakes more than you'd like.\n" + //
                                "The flame swells and the figure steps into the light. He's a tall man in an oilskin coat, his face worn thin as old parchment, his eyes the same amber as the lantern. \"Then the lantern chose you,\" he says. \"I'm Marrow. Or what's left of him. Two of the three bells are already broken. The third must ring only at the top of the tower, at midnight. Anywhere else, and the sea comes in.\"\n" + //
                                "He lays a cold, weightless hand on the lantern. The engraving on its base glows, and behind you the iron door unlocks with a heavy clunk.");
        g.c1.setText("Go through the iron door and start climbing");
        g.c2.setText("Ask Marrow who broke the first two bells");
        //g.c1.onClick(() -> aaaa());
        //g.c2.onClick(() -> aaab());
    }
    public void aab(){
        g.res.setText(
            "You raise the lantern. The flame doesn't flicker. It flees, shrinking down into the wick as the shape in the dark leans closer. For one moment you see it clearly: a coat, a hat, and nothing between them but drifting salt.\n" + //
                                "It takes the lantern from your hand as gently as a parent taking a toy from a child. The light goes out.\n" + //
                                "The ticking starts again, right beside you this time, and it doesn't stop.");
        g.fin();
    }
    public void aba(){
        g.res.setText(
            "You dash along the walkway as the water churns behind you. Something cold brushes your ankle and you stumble, cracking your knee on the pedestal. You snatch up the logbook anyway.\n" + //
                                "The last entry is in a shaky hand, the ink still wet: \"Night 41. The bells are not warnings. They are locks. Two are broken. If the third breaks, whatever sleeps beneath the island wakes. Do not trust the voice in the dark.\"\n" + //
                                "Behind you, a long pale hand pulls itself up onto the walkway.");
        g.c1.setText("Swing the burning lantern at the hand");
        g.c2.setText("Retreat through the iron door and bar it behind you");
        g.stat(2,"Marrow's logbook");
        //g.c1.onClick(() -> abaa());
        //g.c2.onClick(() -> abab());
    }
    public void abb(){
        g.res.setText(
            "You sprint past the pedestal, the walkway shuddering under your boots. The blue door is almost within reach. You hit it with your shoulder and it flies open.\n" + //
                                "There is no room beyond it. There is only a sheer drop into a sea cave, lit blue by something enormous and slowly moving far below. The momentum carries you over the edge.\n" + //
                                "The last thing you hear is the ticking, much louder now, and much closer.");
        g.fin();
    }
    public void baa(){
        g.res.setText(
            "You sprint through the open door into the wind. A spiral staircase winds up into the dark, its iron steps slick with spray. You take them two at a time, the silver key biting into your palm.\n" + //
                                "Near the top, the staircase ends at a heavy oak door with a brass keyhole. It's the lamp room. You push the key in and it slides home, but it won't turn. Something in the lock is waiting for the right time, and the right time was 11:47.\n" + //
                                "Far below, the clock begins to tick again, and it's ticking faster.");
        g.c1.setText("Force the key with all your strength");
        g.c2.setText("Climb out onto the storm-swept gallery outside");
        //g.c1.onClick(() -> baaa());
        //g.c2.onClick(() -> baab());
    }
    public void bab(){
        g.res.setText(
            "You run back and seize the minute hand with both fists. It resists, then gives with a groan of old brass. You wind it backward: 11:47.\n" + //
                                "The tower exhales. The silver key glows in your pocket, and the clock begins to tick backward, faster and faster. The scrapes on your hands fade. The ache in your chest lifts. The passage walls dissolve like wet ink.\n" + //
                                "You open your eyes on a cold stone floor beneath a cracked ceiling. A small brass lantern sits beside you, unlit. Somewhere below, something is ticking.");
        g.fin();
    }
    public void bba(){
        g.res.setText(
            "You slide your hand past the bound bell, your fingertips a breath from the wire. The rags slip loose and the bell tips in its cradle.\n" + //
                                "TOLL. The sound hits you like a wave, and your knees buckle. You grab the key anyway: small, iron, with a paper tag that reads Cellar.\n" + //
                                "\"One more,\" the whisper begs. \"One more and I can't hold it.\" Behind the clock, a hatch in the floor has swung open on its own, and a draft of salt air rises from the dark below.");
        g.stat(2,"Small iron key tagged \"Cellar\"");
        g.c1.setText("Re-tie the rags before anything else");
        g.c2.setText("Drop through the hatch at once");
        //g.c1.onClick(() -> bbaa());
        //g.c2.onClick(() -> bbab());
    }
    public void bbb(){
        g.res.setText(
            "You pull the rags tight and twist the wire down hard. The bell goes still. The whisper lets out a long, grateful sigh: \"Thank you. Stay with me.\"\n" + //
                                "The ticking slows, and the clock's cracked face begins to mend itself. Behind you, the passage you came through fades into plain stone wall, and the glass door clicks shut.\n" + //
                                "You are safe, and the third bell will never ring. But years from now, someone will find a clock in a round room with a keeper who never left.");
        g.fin();
    }
    /*public void (){
        g.res.setText(
            "");
        g.c1.setText("");
        g.c2.setText("");
        g.c1.onClick(() -> ());
        g.c2.onClick(() -> ());
    }
    */

}
