/**
 * The GameInputStrategy interface defines a strategy for handling user input
 * in the SameGame application. Implementing classes can define different input
 * mechanisms, such as mouse or keyboard input.
 *
 * This pattern allows the game controller to support interchangeable input
 * methods without being tightly coupled to one specific implementation.
 * 
 */
public interface GameInputStrategy {

    /**
     * Registers input event listeners with the given controller, model, and view.
     * This sets up the input mechanism (e.g., mouse clicks) to interact with the game.
     *
     * @param controller The main game controller managing state and UI.
     * @param model      The game model representing current game state.
     * @param view       The game view (UI component) to attach listeners to.
     */
    void register(SameGameController controller, SameGameModel model, SameGameView view);

    /**
     * Unregisters input event listeners from the view or other components.
     * This should be called when switching input strategies or cleaning up.
     *
     * @param controller The game controller.
     * @param model      The game model.
     * @param view       The game view from which listeners should be removed.
     */
    void unregister(SameGameController controller, SameGameModel model, SameGameView view);
}
