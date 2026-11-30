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
            "You leave the lantern behind and creep through the dark, one hand on the damp wall.\n" +
            "The ticking leads you down a narrow passage where the air smells of salt and old metal.\n" + //
            "At the end is a small round room. In the center stands a tall brass clock, taller than you, its face cracked and its hands frozen at 11:47.\n" +
            "But the ticking isn't coming from the clock. It's coming from inside it.\n" + //
            "You press your ear to the wooden case. Tick... tick... tick. Then, faintly, you hear a whisper: \"...the third bell... don't let it ring...\"\n" + //
            "You jump back. A small door in the clock's base swings open on its own, revealing a folded scrap of paper and a tarnished silver key.\n"+
            "Behind you, the passage you came through has gone completely black.");
        g.c1.setText("Step into the circle of symbols and read them by lantern light");
        g.c2.setText("Open the rusted iron door");
        g.c1.onClick(() -> ba());
        g.c2.onClick(() -> bb());
    }

    public void aa(){
        g.res.setText(
            "You step inside the circle and hold the lantern low. The symbols aren't random.\n" +
            "Each one is a tiny drawing of a bell, and there are three rows of them.\n" +
            "The first two rows are scratched out with deep, angry gouges. Only the third row is intact.\n" + //
            "The ticking stops.\n" +
            "In the silence, the floor beneath the circle hums,\n" +
            "and a thin line of light traces itself between the symbols, forming an arrow that points at the rusted iron door.\n" + //
            "Then a voice, dry as paper, speaks from the dark: \"Marrow? Is that you? You're late.\"\n" + //
            "The lantern flame shrinks to a bead. Something is standing just outside its glow.");
        g.c1.setText("Answer: \"I'm the new keeper.\"");
        g.c2.setText("Say nothing and hold up the lantern to see what's there");
        g.c1.onClick(() -> aaa());
        g.c2.onClick(() -> aab());
    }
    public void ab(){
        g.res.setText(
            "The door shrieks on its hinges and gives way. Beyond it, a flooded cellar stretches into the dark, the black water perfectly still.\n" +
            "Your lantern lights a narrow stone walkway running across it.\n" + //
            "Halfway along the walkway, a leather-bound logbook sits on a pedestal, its pages dry despite the damp.\n" +
            "On the far side, a second door stands ajar, with a faint blue glow leaking out.\n" + //
            "You take two steps forward and the water ripples. Something large turns over just beneath the surface.\n"+
            "The ticking is coming from under the water now.\n" + //
            "The lantern flickers, as if it can feel it too.");
        g.c1.setText("Hurry to the logbook and read it");
        g.c2.setText("Rush past it to the glowing door");
        g.c1.onClick(() -> aba());
        g.c2.onClick(() -> abb());
    }
    
    public void ba(){
        g.res.setText(
            "You grab the silver key and unfold the paper. The handwriting is shaky:\n"+
            "\"Whoever finds this: the lamp room is sealed. The key fits, but only when the clock reads 11:47.\n"+
            "I have stopped the hands to keep the third bell from ringing. If they move again, I cannot protect you.\"\n" + //
            "Below the note is a rough sketch of the lighthouse, with an X marked on the lamp room at the very top.\n" + //
            "As you finish reading, the clock gives a single, deep TOLL. The sound rattles your teeth. The hands twitch, moving one minute closer to midnight.\n" + //
            "11:48.\n" + //
            "The lights in the passage behind you flicker back on, but the walls are different now.\n"+
            "The door at the end is open, and a cold wind is pouring through it.");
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
            "You lift the latch and the glass swings open. The hands are brass and heavy, frozen at 11:47.\n"+
            "Behind the dial, you see the real mechanism: gears, springs, and in the center a small bell no bigger than your fist, wrapped in rags and bound with wire.\n" + //
            "The whisper comes again, much closer: \"...please... don't unwrap it...\"\n" + //
            "There's a thin gap behind the bell, and in it something glints. Another key, smaller than the silver one, hangs on a hook.\n"+
            "To reach it, you'd have to put your hand right next to the bound bell.\n" + //
            "The rags have begun to loosen on their own.");
        g.c1.setText("Reach in carefully for the small key");
        g.c2.setText("Re-tie the rags and fasten the wire tighter");
        g.c1.onClick(() -> bba());
        g.c2.onClick(() -> bbb());
    }
    public void aaa(){
        g.res.setText(
            "\"I'm the new keeper,\" you say, and your voice shakes more than you'd like.\n" + //
            "The flame swells and the figure steps into the light.\n"+
            "He's a tall man in an oilskin coat, his face worn thin as old parchment, his eyes the same amber as the lantern.\n"+
            "\"Then the lantern chose you,\" he says. \"I'm Marrow. Or what's left of him.\n"+
            "Two of the three bells are already broken. The third must ring only at the top of the tower, at midnight. Anywhere else, and the sea comes in.\"\n" + //
            "He lays a cold, weightless hand on the lantern. The engraving on its base glows, and behind you the iron door unlocks with a heavy clunk.");
        g.c1.setText("Go through the iron door and start climbing");
        g.c2.setText("Ask Marrow who broke the first two bells");
        g.c1.onClick(() -> aaaa());
        g.c2.onClick(() -> aaab());
    }
    public void aab(){
        g.f.setText(
            "You raise the lantern. The flame doesn't flicker. It flees, shrinking down into the wick as the shape in the dark leans closer.\n"+
            "For one moment you see it clearly: a coat, a hat, and nothing between them but drifting salt.\n" + //
            "It takes the lantern from your hand as gently as a parent taking a toy from a child. The light goes out.\n" + //
            "The ticking starts again, right beside you this time, and it doesn't stop.");
        g.fin();
    }
    public void aba(){
        g.res.setText(
            "You dash along the walkway as the water churns behind you.\n"+
            "Something cold brushes your ankle and you stumble, cracking your knee on the pedestal. You snatch up the logbook anyway.\n" + //
            "The last entry is in a shaky hand, the ink still wet: \"Night 41. The bells are not warnings.\n" +
            "They are locks. Two are broken. If the third breaks, whatever sleeps beneath the island wakes. Do not trust the voice in the dark.\"\n" + //
            "Behind you, a long pale hand pulls itself up onto the walkway.");
        g.c1.setText("Swing the burning lantern at the hand");
        g.c2.setText("Retreat through the iron door and bar it behind you");
        g.stat(2,"Marrow's logbook");
        g.c1.onClick(() -> abaa());
        g.c2.onClick(() -> abab());
    }
    public void abb(){
        g.f.setText(
            "You sprint past the pedestal, the walkway shuddering under your boots. The blue door is almost within reach.\n"+
            "You hit it with your shoulder and it flies open.\n" + //
            "There is no room beyond it. There is only a sheer drop into a sea cave, lit blue by something enormous and slowly moving far below.\n"+
            "The momentum carries you over the edge.\n" + //
            "The last thing you hear is the ticking, much louder now, and much closer.");
        g.fin();
    }
    public void baa(){
        g.res.setText(
            "You sprint through the open door into the wind. A spiral staircase winds up into the dark, its iron steps slick with spray.\n"+
            "You take them two at a time, the silver key biting into your palm.\n" + //
            "Near the top, the staircase ends at a heavy oak door with a brass keyhole. It's the lamp room.\n"+
            "You push the key in and it slides home, but it won't turn. Something in the lock is waiting for the right time, and the right time was 11:47.\n" + //
            "Far below, the clock begins to tick again, and it's ticking faster.");
        g.c1.setText("Force the key with all your strength");
        g.c2.setText("Climb out onto the storm-swept gallery outside");
        g.c1.onClick(() -> baaa());
        g.c2.onClick(() -> baab());
    }
    public void bab(){
        g.f.setText(
            "You run back and seize the minute hand with both fists. It resists, then gives with a groan of old brass. You wind it backward: 11:47.\n" + //
            "The tower exhales. The silver key glows in your pocket, and the clock begins to tick backward, faster and faster.\n"+
            "The scrapes on your hands fade. The ache in your chest lifts. The passage walls dissolve like wet ink.\n" + //
            "You open your eyes on a cold stone floor beneath a cracked ceiling.\n"+
            "A small brass lantern sits beside you, unlit. Somewhere below, something is ticking.");
        g.fin();
    }
    public void bba(){
        g.res.setText(
            "You slide your hand past the bound bell, your fingertips a breath from the wire. The rags slip loose and the bell tips in its cradle.\n" + //
            "TOLL. The sound hits you like a wave, and your knees buckle. You grab the key anyway: small, iron, with a paper tag that reads Cellar.\n" + //
            "\"One more,\" the whisper begs. \"One more and I can't hold it.\"\n"+
            "Behind the clock, a hatch in the floor has swung open on its own, and a draft of salt air rises from the dark below.");
        g.stat(2,"Small iron key tagged \"Cellar\"");
        g.c1.setText("Re-tie the rags before anything else");
        g.c2.setText("Drop through the hatch at once");
        g.c1.onClick(() -> bbaa());
        g.c2.onClick(() -> bbab());
    }
    public void bbb(){
        g.f.setText(
            "You pull the rags tight and twist the wire down hard. The bell goes still. The whisper lets out a long, grateful sigh: \"Thank you. Stay with me.\"\n" + //
            "The ticking slows, and the clock's cracked face begins to mend itself.\n"+
            "Behind you, the passage you came through fades into plain stone wall, and the glass door clicks shut.\n" + //
            "You are safe, and the third bell will never ring. But years from now, someone will find a clock in a round room with a keeper who never left.");
        g.fin("the Quiet Ending");
    }
    public void aaaa(){
        g.res.setText(
            "Marrow drifts ahead of you, and the cellar water goes flat and silent where he passes.\n"+
            "When the pale hand rises from the dark, he only looks at it, and it sinks away again.\n" + //
            "At the far end, the blue door waits. \"That door would have swallowed you alone,\" he murmurs. \"Only a keeper can open it.\"\n"+
            "You push, and it swings onto a spiral staircase, its iron steps climbing into the dark.\n" + //
            "Marrow stops at the threshold. \"I can go no higher. At the top, the third bell will ask you for something. Choose carefully.\"\n"+
            "Then he fades, and the climb is yours alone.\n" + //
            "The lantern burns steady all the way up. At the last step, the lamp room door stands open, and you can hear the bell humming.");
        g.c1.setText("Step into the lamp room and face the bell");
        g.c2.setText("Wait outside the door until the clock below strikes midnight");
        g.c1.onClick(() -> aaaaa());
        g.c2.onClick(() -> aaaab());
    }
    public void aaab(){
        g.f.setText(
            "Marrow's face goes slack. For a long moment the only sound is the ticking.\n" + //
            "\"I did,\" he says. \"My brother was lost to the sea, and I thought that if I broke the bells, the sea would give him back.\n"+
            "It gave back nothing. Only silence, and the hunger that came with it.\"\n" + //
            "The lantern gutters. Marrow's coat comes apart into salt and spray, and the iron door swings open on its own.\n"+
            " You hear the third bell begin to ring, long before midnight, long before the top of the tower.\n"+
            "Water starts pouring in through the cracks in the ceiling.");
        g.fin();
    }
    public void abaa(){
        g.f.setText(
            "You swing, and the lantern connects with a crack.\n"+
            "The pale hand shrieks and recoils, but the glass shatters, and the flame spills across the walkway in a burst of sparks.\n" + //
            "For one second you see everything: the cellar, the logbook, and a hundred pale hands rising from the water.\n"+ 
            "Then the fire gutters out.\n" + //
            "In the dark, the ticking is all around you.\n"+
            "Cold fingers close around your wrists, gently, patiently, and you are drawn down into the quiet.");
        g.fin("Ending: the Keeper's Confession");
    }
    public void abab(){
        g.res.setText(
            "You throw yourself through the doorway and slam the iron door.\n"+
            "The bolt scrapes home. On the other side, something heavy strikes the metal once, twice, and then goes still.\n" + //
            "You lean against the door, breathing hard. The lantern still burns.\n"+
            "Ahead, you notice what you missed before: a spiral staircase in the shadows, winding up into the tower.\n" + //
            "You climb. The logbook is tucked under your arm, and its last page is warm against your ribs.\n"+
            "On the landing, a round window shows the storm tearing at the sea, and above you, a faint golden light spills from the lamp room.");
        g.c1.setText("Stop and read the logbook's last page by lantern light");
        g.c2.setText("Keep climbing without stopping");
        g.c1.onClick(() -> ababa());
        g.c2.onClick(() -> ababb());
    }
    public void baaa(){
        g.f.setText(
            "You brace your shoulder against the door and throw your weight onto the key.\n"+
            "The brass groans, and then the silver key snaps off in the lock with a sharp, bright ping.\n" + //
            "The lock begins to glow, then to hum. You pull at the door, but it won't move. Below you, the clock ticks faster and faster.\n" + //
            "At midnight, the third bell rings by itself.\n"+
            "The sound goes through the tower like a blade, and the iron stairs beneath you come apart, one step after another.");
        g.fin("Locked Out");
    }
    public void baab(){
        g.f.setText(
            "You shove open a narrow window and crawl out onto the gallery, a ring of rusted iron railing around the top of the tower.\n"+ 
            "The storm hits you like a fist. Rain and spray whip across the platform, and far below, the sea hammers the rocks.\n" + //
            "Through the glass, you can see the lamp room, the great lens, and the bell hanging in its center.\n"+
            "If you can just reach the other window along the rail...\n" + //
            "The railing gives way under your hand. For a moment you're hanging in the dark with nothing beneath your feet but the roar of the sea.");
        g.fin("Swept Away");
    }
    public void bbaa(){
        g.res.setText(
            "You pull the rags tight and twist the wire down hard. The bell shivers, then goes still.\n"+ 
            "The whisper lets out a breath it must have been holding for years.\n" + //
            "\"I am the third bell's voice,\" it says. \"Marrow bound me here so I could not ring.\n"+
            "But the lamp room is where I belong. The cellar key opens the hatch below the lens. Take me there, and the sea can be sent away.\"\n" + //
            "The cracked clock face swings open, and the bell's small iron clapper drops into your palm, cold and heavy.\n"+
            "The hatch in the floor is still open, and the salt air rises from it, patient and cold.");
        g.stat("the bell's iron clapper");
        g.c1.setText("Take the hatch down and find the lock the cellar key opens");
        g.c2.setText("Stay and ask the whisper what the sea wants");
        g.c1.onClick(() -> bbaaa());
        g.c2.onClick(() -> bbaab());
    }
    public void bbab(){
        g.f.setText(
            "You lower yourself through the hatch and down a rusted ladder. At the bottom, cold water laps at your boots.\n"+
            "It's a cellar, low and vaulted, and the walls drip with something darker than seawater.\n" + //
            "On the far wall, a lock the size of your hand glints in the dark, and your small iron key fits it perfectly.\n"+ 
            "But the water around your ankles is rising, quickly, and above you, the clock begins to toll.\n" + //
            "TOLL. The second bell. TOLL. The third. The hatch slams shut, and the cellar fills from the floor to the ceiling.");
        g.fin("Drowned in the Cellar");
    }
    public void aaaaa(){
        g.res.setText(
            "You push the door and step into the lamp room.\n"+ 
            "It's a circle of glass and brass, wind howling against the windows, the great lens turning slowly though no one has wound it.\n"+
            "In the center, hanging from a black iron beam, is the third bell.\n"+ 
            "It's taller than you, its bronze dark with salt, a thin crack running down one side.\n" + //
            "Beyond the glass, the sea presses against the tower like a hand, and something vast moves inside it.\n"+
            "The bell hums, and the hum becomes a voice you feel in your teeth: \"A keeper's light for a keeper's lock.\"\n" + //
            "Your lantern flame leans toward the bell, trembling, as if it wants to go. Behind you, the door swings shut.");
        g.c1.setText("Offer the lantern's flame to the bell");
        g.c2.setText("Smash the bell before it can take your light");
        g.c1.onClick(() -> aaaaaa());
        g.c2.onClick(() -> aaaaab());
    }
    public void aaaab(){
        g.f.setText(
            "You sit on the top step with the lantern in your lap and listen to the storm. Far below, the clock ticks, and you count each tick. 11:58. 11:59.\n" + //
            "Marrow's voice drifts up the stairwell, thinner each time: \"Go in, keeper. Go in.\" Then it's gone.\n" + //
            "At midnight, the bell rings by itself, a single note that flattens the storm to silence.\n"+ 
            "The door slams shut. The lantern goes dark. The bell asked its question, and nobody was there to answer.");
        g.fin();
    }
    public void ababa(){
        g.res.setText(
            "You sit on the step and open the logbook. The final page isn't a warning.\n"+
            "It's a letter: \"Tobias, if you can hear me, the bells are not locks to keep you out.\n"+ 
            "They are the way home. Ring all three together, and the sea will let you go.\"\n" + //
            "Below it, in a different, shakier hand: \"Whoever finds this, say his name at the third bell.\"\n" + //
            "The lantern flame bends over the page as if it's listening. Far below, the iron door begins to buckle, and the climb ahead has never looked so short.");
        g.c1.setText("Climb to the lamp room and read the name aloud to the bell");
        g.c2.setText("Tear out the page and burn it in the lantern flame, so the sea can never use it");
        g.c1.onClick(() -> ababaa());
        g.c2.onClick(() -> ababab());
    }
    public void ababb(){
        g.f.setText(
            "You take the stairs at a run, the logbook bouncing against your ribs, unread.\n"+
            "The iron door gives way behind you with a scream of metal, and something heavy begins to climb.\n" + //
            "You burst into the lamp room at 11:59. The bell hangs in front of you, humming, and you don't know what it wants.\n"+
            "The rope is the only thing in reach, so you grab it and pull.\n" + //
            "The bell rings once, too early, with nothing said and nothing offered. The sea answers.");
        g.fin("Too Soon");
    }
    public void bbaaa(){
        g.res.setText(
            "You climb down the ladder, the water cold at your ankles but not rising.\n"+ 
            "When you sweep your hand along the wall, the small key finds a lock you couldn't see before.\n"+
            "A narrow iron door swings open onto a ladder hidden inside the tower wall, its rungs worn smooth by years of someone climbing them.\n" + //
            "You climb for what feels like forever. At the top, a trapdoor.\n"+
            "You push it up and you're standing under the great lens in the lamp room, with the third bell above you, its mouth open and empty.\n"+
            "The clapper in your hand grows warm.\n" + //
            "\"Please,\" the whisper says from the clapper itself. \"Midnight is minutes away.\"");
        g.c1.setText("Fit the clapper into the bell and ring it at midnight");
        g.c2.setText("Throw the clapper out the window into the sea");
        g.c1.onClick(() -> bbaaaa());
        g.c2.onClick(() -> bbaaab());
    }
    public void bbaab(){
        g.f.setText(
            "The whisper is quiet for a long time. Then: \"The sea wants a keeper. It always has.\n"+
            "Marrow gave it years, but never his whole life, and it has been hungry ever since.\"\n" + //
            "You open your mouth to answer. Before you can, the wire around the bell snaps with a sound like a gunshot, and the rags fall away in a heap.\n" + //
            "The bell rings the third time, and the floor drops away beneath the clock.");
        g.fin();
    }
    public void aaaaaa(){
        g.f.setText(
            "You hold out the lantern and open its little glass door.\n"+ 
            "The flame leaps out, golden and willing, and sinks into the crack in the bell. The crack closes like a healing wound.\n" + //
            "The bell rings one pure note, and the storm hears it. The sea draws back from the glass, wave by wave, until the tower stands in moonlight.\n"+
            "The great lens catches fire without a hand, and its beam sweeps out across the water.\n" + //
            "Marrow stands at the top of the stairs, whole for a moment, his coat dry. \"Thank you, keeper,\" he says, and then he's gone.\n" + //
            "In the morning, a fishing boat finds an island with a lighthouse that has been dark for forty years, now lit.\n"+ 
            "On the base of the lantern, under E. Marrow, Keeper, a second name has appeared. It's yours.");
        g.fin("Ending: The Keeper's Light");
    }
    public void aaaaab(){
        g.f.setText(
            "You swing the lantern with both hands. The brass strikes the crack and the bell splits open like an egg.\n"+ 
            "A sound comes out of it, not a ring but a long, sorrowful breath.\n" + //
            "The windows burst inward. The sea pours in, cold and total, and the lantern goes dark in your hand.\n"+
            "The ticking stops, and you finally understand what it was counting.");
        g.fin("Ending: The Sea Wins");
    }
    public void ababaa(){
        g.f.setText(
            "You climb the last steps and walk to the bell, the logbook shaking in your hands. \"Tobias,\" you read aloud. \"Tobias Marrow. Come home.\"\n" + //
            "The bell doesn't ring. It sings. Three notes, one after another, one for each bell, even the broken ones, as if they have all been waiting to ring together.\n" + //
            "The sea rises against the glass, and in it you see not a monster but a young man, pale and smiling, standing in the water.\n" +
            "A wave folds around him like a coat and carries him up into the dawn, and the water goes still.\n" + //
            "On the stairs behind you, a warm hand rests on your shoulder.\n"+ 
            "\"You are the best keeper this lighthouse has ever had,\" Marrow says. \"Stay or go as you like. The bells will keep.\"\n" + //
            "At sunrise, all three bells ring on their own, and they ring every morning after.");
        g.fin("Secret Ending: Home");
    }
    public void ababab(){
        g.f.setText(
            "You hold the page to the lantern flame. The paper catches, curls, and drifts to the floor as ash.\n" + //
            "In the lamp room, the bell waits, humming. You say nothing.\n"+
            "At midnight, it rings once, a clear note with no name in it, and the sea listens for something it recognizes.\n"+ 
            "It hears nothing.\n" + //
            "The water retreats, but the sea takes the bell's voice with it.\n"+
            "The lighthouse stands silent from that night on, and sometimes, in storms, you hear someone far below saying a name you never learned.");
        g.fin("Bittersweet Ending: The Lost Name");
    }
    public void bbaaaa(){
        g.f.setText(
            "You lift the clapper into the bell, and it seats with a deep, satisfied click.\n"+ 
            "The whisper comes out of the metal now, loud and joyful: \"Thank you.\"\n" + //
            "At midnight, you pull the rope. The bell rings, warm and enormous, and the sound carries for miles.\n" +
            "The sea hears it and loosens its grip, and the storm breaks apart over the water.\n" + //
            "At dawn, the lighthouse stands clear against a pale sky, its voice restored.\n"+ 
            "When you pass the bell, it hums, and the whisper says, \"Good morning, keeper.\"");
        g.fin("Good Ending: The Third Bell");
    }
    public void bbaaab(){
        g.f.setText(
            "You hurl the clapper through the window, and it vanishes into the dark water. The whisper screams, a thin cry that the wind tears away.\n" + //
            "The bell goes mute, with nothing to ring it and no voice to speak for it.\n"+
            "Midnight passes. The sea rises, patient and cold, and fills the tower floor by floor, until the great lens is the last light beneath the waves.");
        g.fin("Ending: Silence");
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
