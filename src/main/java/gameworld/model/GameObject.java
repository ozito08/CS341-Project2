package gameworld.model;

import java.util.List;

public abstract class GameObject {
    private static final int MANUAL_SPEED = 6;
    private static final int AUTOMATIC_SPEED = 3;

    private final SpriteType type;
    private final List<Direction> allowedDirections;
    private int x;
    private int y;
    private Direction facing;

    protected GameObject(SpriteType type, int x, int y, Direction facing,
                         List<Direction> allowedDirections) {
        this.type = type;
        this.x = x;
        this.y = y;
        this.facing = facing;
        this.allowedDirections = List.copyOf(allowedDirections);
    }

    // A null direction represents an idle object for this tick.
    protected abstract Direction automaticDirection();

    protected void reachedBoundary() {
        // Objects without an autonomous route have no turn to make.
    }

    public final boolean allows(Direction direction) {
        return direction != null && allowedDirections.contains(direction);
    }

    // Template Method: every sprite shares movement, facing and boundary rules.
    final void advance(boolean selected, Direction input, int width, int height,
                       SpriteMetrics metrics) {
        Direction direction = selected ? input : automaticDirection();
        boolean moving = allows(direction);
        if (moving) {
            facing = direction;
        }

        SpriteMetrics.Size size = metrics.sizeOf(type, facing);
        int maxX = Math.max(0, width - size.width());
        int maxY = Math.max(0, height - size.height());
        x = clamp(x, maxX);
        y = clamp(y, maxY);
        if (!moving) {
            return;
        }

        int speed = selected ? MANUAL_SPEED : AUTOMATIC_SPEED;
        x = clamp(x + direction.dx() * speed, maxX);
        y = clamp(y + direction.dy() * speed, maxY);
        boolean atBoundary = switch (direction) {
            case UP -> y == 0;
            case DOWN -> y == maxY;
            case LEFT -> x == 0;
            case RIGHT -> x == maxX;
        };
        if (!selected && atBoundary) {
            reachedBoundary();
        }
    }

    private static int clamp(int value, int maximum) {
        return Math.max(0, Math.min(value, maximum));
    }

    final WorldModel.SpriteState state() {
        return new WorldModel.SpriteState(type, x, y, facing);
    }
}
