package gameworld.view;

import gameworld.model.Direction;
import gameworld.model.SpriteMetrics;
import gameworld.model.SpriteType;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.EnumMap;
import java.util.Map;
import javax.imageio.ImageIO;

public final class SpriteAtlas implements SpriteMetrics {
    private final Map<SpriteType, Map<Direction, BufferedImage>> images =
            new EnumMap<>(SpriteType.class);

    public SpriteAtlas() {
        load(SpriteType.A, Direction.UP, "Type_A_Up.png");
        load(SpriteType.A, Direction.DOWN, "Type_A_Down.png");
        load(SpriteType.B, Direction.UP, "Type_B__Up.png");
        load(SpriteType.B, Direction.DOWN, "Type_B_Down.png");
        load(SpriteType.B, Direction.LEFT, "Type_B_Left.png");
        load(SpriteType.B, Direction.RIGHT, "Type_B_Right.png");
        load(SpriteType.C, Direction.LEFT, "Type_C_Left.png");
        load(SpriteType.C, Direction.RIGHT, "Type_C_Right.png");
        load(SpriteType.D, Direction.UP, "Type_D_Up.png");
        load(SpriteType.D, Direction.DOWN, "Type_D_Down.png");
        load(SpriteType.D, Direction.LEFT, "Type_D_Left.png");
        load(SpriteType.D, Direction.RIGHT, "Type_D_Right.png");
    }

    private void load(SpriteType type, Direction direction, String file) {
        try (InputStream stream = SpriteAtlas.class.getResourceAsStream("/images/" + file)) {
            if (stream == null) {
                throw new IOException("Missing sprite " + file);
            }
            BufferedImage image = ImageIO.read(stream);
            if (image == null) {
                throw new IOException("Invalid sprite " + file);
            }
            images.computeIfAbsent(type, key -> new EnumMap<>(Direction.class))
                    .put(direction, image);
        } catch (IOException error) {
            throw new UncheckedIOException(error);
        }
    }

    BufferedImage imageOf(SpriteType type, Direction direction) {
        return images.get(type).get(direction);
    }

    @Override
    public Size sizeOf(SpriteType type, Direction facing) {
        BufferedImage image = imageOf(type, facing);
        return new Size(image.getWidth(), image.getHeight());
    }
}
