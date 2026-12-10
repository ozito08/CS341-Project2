package gameworld;

import gameworld.controller.GameController;
import gameworld.model.Type_A_GameObject;
import gameworld.model.Type_B_GameObject;
import gameworld.model.Type_C_GameObject;
import gameworld.model.Type_D_GameObject;
import gameworld.model.WorldModel;
import gameworld.view.Canvas;
import gameworld.view.SpriteAtlas;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;

public final class GameWorld {
    private GameWorld() {}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GameWorld::createWindow);
    }

    private static void createWindow() {
        SpriteAtlas atlas = new SpriteAtlas();
        WorldModel model = new WorldModel(List.of(
                new Type_A_GameObject(72, 90),
                new Type_B_GameObject(410, 100),
                new Type_C_GameObject(130, 430),
                new Type_D_GameObject(490, 460)), atlas);
        Canvas canvas = new Canvas(model, atlas);
        JFrame window = new JFrame("Game World");
        window.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        window.add(canvas, BorderLayout.CENTER);
        JLabel controls = new JLabel("Tab to select a sprite  •  Arrow keys to move it",
                SwingConstants.CENTER);
        controls.setBorder(new EmptyBorder(8, 12, 8, 12));
        window.add(controls, BorderLayout.SOUTH);
        window.pack();
        window.setMinimumSize(new Dimension(360, 320));
        window.setLocationRelativeTo(null);

        new GameController(model, canvas).start(window);
    }
}
