package gameworld;

import gameworld.controller.GameController;
import gameworld.model.Type_A_GameObject;
import gameworld.model.Type_D_GameObject;
import gameworld.model.WorldModel;
import gameworld.view.Canvas;
import gameworld.view.SpriteAtlas;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import javax.swing.JComponent;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class CanvasTest {
    @Test
    void tabBindingMovesTheVisibleOutlineOncePerPress() throws InvocationTargetException,
            InterruptedException {
        SwingUtilities.invokeAndWait(() -> {
            SpriteAtlas atlas = new SpriteAtlas();
            WorldModel model = new WorldModel(List.of(
                    new Type_A_GameObject(10, 10), new Type_D_GameObject(220, 10)), atlas);
            Canvas canvas = new Canvas(model, atlas);
            canvas.setSize(420, 200);
            new GameController(model, canvas);
            int blue = new Color(35, 92, 180).getRGB();

            BufferedImage initial = render(canvas);
            assertEquals(blue, initial.getRGB(40, 11));
            assertNotEquals(blue, initial.getRGB(250, 11));

            invokeTab(canvas, false);
            invokeTab(canvas, false);
            BufferedImage next = render(canvas);
            assertEquals(1, model.selectionIndex());
            assertEquals(blue, next.getRGB(250, 11));
            assertNotEquals(blue, next.getRGB(40, 11));

            invokeTab(canvas, true);
            invokeTab(canvas, false);
            assertEquals(0, model.selectionIndex());
        });
    }

    private BufferedImage render(Canvas canvas) {
        BufferedImage image = new BufferedImage(canvas.getWidth(), canvas.getHeight(),
                BufferedImage.TYPE_INT_RGB);
        var graphics = image.createGraphics();
        try {
            canvas.paint(graphics);
        } finally {
            graphics.dispose();
        }
        return image;
    }

    private void invokeTab(Canvas canvas, boolean release) {
        KeyStroke stroke = KeyStroke.getKeyStroke(KeyEvent.VK_TAB, 0, release);
        Object binding = canvas.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).get(stroke);
        canvas.getActionMap().get(binding).actionPerformed(
                new ActionEvent(canvas, ActionEvent.ACTION_PERFORMED, "Tab"));
    }
}
