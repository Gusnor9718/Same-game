public interface GameInputStrategy {
    void register(SameGameController controller, SameGameModel model, SameGameView view);
    void unregister(SameGameController controller, SameGameModel model, SameGameView view);
}

