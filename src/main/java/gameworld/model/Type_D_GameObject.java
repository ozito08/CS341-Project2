package gameworld.model;

import java.util.List;

public final class Type_D_GameObject extends GameObject {
    public Type_D_GameObject(int x, int y) {
        super(SpriteType.D, x, y, Direction.UP, List.of(Direction.values()));
    }

    @Override
    protected Direction automaticDirection() {
        return null;
    }
}
