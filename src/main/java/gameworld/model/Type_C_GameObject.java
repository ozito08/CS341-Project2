package gameworld.model;

import java.util.List;

public final class Type_C_GameObject extends PatrollingGameObject {
    public Type_C_GameObject(int x, int y) {
        super(SpriteType.C, x, y, List.of(Direction.RIGHT, Direction.LEFT));
    }
}
