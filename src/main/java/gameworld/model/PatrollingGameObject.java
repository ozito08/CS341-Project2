package gameworld.model;

import java.util.List;

abstract class PatrollingGameObject extends GameObject {
    private final List<Direction> route;
    private int nextLeg;

    protected PatrollingGameObject(SpriteType type, int x, int y, List<Direction> route) {
        super(type, x, y, route.get(0), route);
        this.route = List.copyOf(route);
    }

    @Override
    protected final Direction automaticDirection() {
        return route.get(nextLeg);
    }

    @Override
    protected final void reachedBoundary() {
        nextLeg = (nextLeg + 1) % route.size();
    }
}
