package gameworld.model;

import java.util.List;
import java.util.Objects;

public final class WorldModel {
    private final List<GameObject> objects;
    private final SpriteMetrics metrics;
    private int selectionIndex;

    public WorldModel(List<GameObject> objects, SpriteMetrics metrics) {
        if (objects.isEmpty()) {
            throw new IllegalArgumentException("The world requires at least one game object");
        }
        this.objects = List.copyOf(objects);
        this.metrics = Objects.requireNonNull(metrics);
    }

    public int selectionIndex() {
        return selectionIndex;
    }

    public void selectNext() {
        selectionIndex = (selectionIndex + 1) % objects.size();
    }

    public boolean selectionAllows(Direction direction) {
        return objects.get(selectionIndex).allows(direction);
    }

    public void tick(int width, int height, Direction input) {
        for (int index = 0; index < objects.size(); index++) {
            objects.get(index).advance(index == selectionIndex, input, width, height, metrics);
        }
    }

    public List<SpriteState> sprites() {
        return objects.stream().map(GameObject::state).toList();
    }

    public record SpriteState(SpriteType type, int x, int y, Direction facing) {}
}
