package com.game.mario;

import java.util.ArrayList;
import java.util.List;

public class StoryManager {
    
    private List<StorySegment> story;
    private int currentLevel = 1;
    
    public StoryManager() {
        story = new ArrayList<>();
        initializeStory();
    }
    
    private void initializeStory() {
        story.add(new StorySegment(0, 
            "INTRO",
            "Welcome, brave hero! The kingdom has been invaded by dark creatures.\nThe evil Shadow Lord has stolen the Crystal of Light!\nYou must journey through 10 dangerous lands across 2 realms to retrieve it.\nUse ARROW KEYS to move, SPACE to jump. Collect coins and defeat enemies!"));
        
        story.add(new StorySegment(1,
            "AREA 1 - LEVEL 1: Green Valley",
            "Your journey begins in the peaceful Green Valley.\nBut danger lurks! Dark creatures have infested this once-safe land.\nDefeat them and move forward to save the kingdom!"));
        
        story.add(new StorySegment(2,
            "AREA 1 - LEVEL 2: Forest Path",
            "You venture deeper into the enchanted forest.\nThe trees whisper warnings of greater dangers ahead.\nStay alert and collect as many coins as you can!"));
        
        story.add(new StorySegment(3,
            "AREA 1 - LEVEL 3: River Crossing",
            "A mighty river blocks your path!\nUse the floating platforms to cross safely.\nOne wrong move and you'll fall into the rushing waters below!"));
        
        story.add(new StorySegment(4,
            "AREA 1 - LEVEL 4: Castle Walls",
            "You've reached the ancient castle walls!\nScale these towering heights and defeat the guardians.\nThe Light Realm's exit is just beyond!"));
        
        story.add(new StorySegment(5,
            "AREA 1 - LEVEL 5 [BOSS]: Tower Summit",
            "The final challenge of the Light Realm awaits!\nA colossal Tower Guardian blocks the portal.\nDefeat the boss to prove yourself worthy of entering the Shadow Realm!"));
        
        story.add(new StorySegment(6,
            "AREA 2 - LEVEL 6: Dark Gate",
            "You've entered the Shadow Realm - a land of eternal darkness!\nThe air is thick with evil magic.\nThe Shadow Lord's fortress is somewhere ahead. Be brave!"));
        
        story.add(new StorySegment(7,
            "AREA 2 - LEVEL 7: Haunted Mines",
            "You descend into the abandoned mines haunted by restless spirits.\nStrange sounds echo through the dark tunnels.\nKeep moving forward - there's no turning back now!"));
        
        story.add(new StorySegment(8,
            "AREA 2 - LEVEL 8: Lava Caverns",
            "The heat is unbearable! Pools of molten lava bubble below.\nOne misstep means certain doom!\nNavigate carefully through this infernal landscape!"));
        
        story.add(new StorySegment(9,
            "AREA 2 - LEVEL 9: Sky Fortress",
            "You've reached the Shadow Lord's floating fortress in the sky!\nHis most powerful minions guard these heights.\nThis is it - the final battle is just ahead!"));
        
        story.add(new StorySegment(10,
            "AREA 2 - LEVEL 10 [BOSS]: Final Confrontation",
            "The Shadow Lord reveals his true form!\nSurvive his relentless attacks and strike back whenever you can.\nOnly by defeating this boss will the Crystal of Light be restored!"));
        
        story.add(new StorySegment(11,
            "VICTORY!",
            "Congratulations, Hero! You have defeated the Shadow Lord!\nThe Crystal of Light has been restored to the kingdom.\nPeace has returned to both the Light and Shadow Realms.\nYou are a true champion! Thank you for playing!"));
    }
    
    public StorySegment getStoryForLevel(int level) {
        for (StorySegment segment : story) {
            if (segment.getLevel() == level) {
                return segment;
            }
        }
        return null;
    }
    
    public StorySegment getIntro() {
        return story.get(0);
    }
    
    public StorySegment getVictory() {
        return story.get(story.size() - 1);
    }
    
    public static class StorySegment {
        private int level;
        private String title;
        private String text;
        
        public StorySegment(int level, String title, String text) {
            this.level = level;
            this.title = title;
            this.text = text;
        }
        
        public int getLevel() { return level; }
        public String getTitle() { return title; }
        public String getText() { return text; }
    }
}
