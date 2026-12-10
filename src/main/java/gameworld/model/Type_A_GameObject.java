package gameworld.model;

import java.util.List;

public final class Type_A_GameObject extends PatrollingGameObject {
    public Type_A_GameObject(int x, int y) {
        super(SpriteType.A, x, y, List.of(Direction.DOWN, Direction.UP));
    }
}
