package gameworld.model;

import java.util.List;

public final class Type_B_GameObject extends PatrollingGameObject {
    public Type_B_GameObject(int x, int y) {
        super(SpriteType.B, x, y,
                List.of(Direction.RIGHT, Direction.DOWN, Direction.LEFT, Direction.UP));
    }
}
