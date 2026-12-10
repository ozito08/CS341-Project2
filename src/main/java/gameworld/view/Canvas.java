package gameworld.view;

import gameworld.model.WorldModel;
import gameworld.model.WorldModel.SpriteState;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.List;
import javax.swing.JPanel;

public final class Canvas extends JPanel {
    private static final long serialVersionUID = 1L;
    private static final Color SELECTION_COLOR = new Color(35, 92, 180);

    private final WorldModel model;
    private final SpriteAtlas atlas;

    public Canvas(WorldModel model, SpriteAtlas atlas) {
        this.model = model;
        this.atlas = atlas;
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(800, 800));
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        List<SpriteState> sprites = model.sprites();
        int selection = model.selectionIndex();

        for (int index = 0; index < sprites.size(); index++) {
            if (index != selection) {
                drawSprite(graphics, sprites.get(index));
            }
        }

        SpriteState selected = sprites.get(selection);
        drawSprite(graphics, selected);
        BufferedImage image = atlas.imageOf(selected.type(), selected.facing());
        Graphics2D outline = (Graphics2D) graphics.create();
        try {
            outline.setColor(SELECTION_COLOR);
            outline.setStroke(new BasicStroke(2));
            outline.drawRect(selected.x() + 1, selected.y() + 1,
                    image.getWidth() - 3, image.getHeight() - 3);
        } finally {
            outline.dispose();
        }
    }

    private void drawSprite(Graphics graphics, SpriteState sprite) {
        graphics.drawImage(atlas.imageOf(sprite.type(), sprite.facing()),
                sprite.x(), sprite.y(), this);
    }
}
