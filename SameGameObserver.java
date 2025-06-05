/**
 * The SameGameObserver interface should be implemented by any class
 * that wants to observe events from the SameGameModel.
 * 
 * Observers are notified with a string event type when something
 * of interest happens in the game (e.g., "removeGroup", "isGameWon", "print").
 */
public interface SameGameObserver {

    /**
     * Called when an event occurs in the game model.
     *
     * @param eventType A string representing the type of event.
     */
    void onEvent(String eventType);
}


