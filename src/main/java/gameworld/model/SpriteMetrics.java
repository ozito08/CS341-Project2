package gameworld.model;

public interface SpriteMetrics {
    Size sizeOf(SpriteType type, Direction facing);

    record Size(int width, int height) {}
}
