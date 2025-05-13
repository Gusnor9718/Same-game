public class SoundObserver implements SameGameObserver{
    @Override
    public void onEvent(String soundType) {
        if (soundType.equals("group_removed")) {
            // play sound for removing a group
            System.out.println(" Playing group removed sound...");
        } else if (soundType.equals("game_won")) {
            // play victory sound
            System.out.println(" Playing victory sound...");
        }
    }
    
}
