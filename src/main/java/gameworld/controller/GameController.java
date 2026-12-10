package gameworld.controller;

import gameworld.model.Direction;
import gameworld.model.WorldModel;
import gameworld.view.Canvas;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.KeyStroke;
import javax.swing.Timer;

public final class GameController {
    private final WorldModel model;
    private final Canvas canvas;
    private final Timer timer;
    private final List<Direction> heldDirections = new ArrayList<>();
    private boolean tabHeld;

    public GameController(WorldModel model, Canvas canvas) {
        this.model = model;
        this.canvas = canvas;
        timer = new Timer(25, event -> tick());
        canvas.setFocusable(true);
        canvas.setFocusTraversalKeysEnabled(false);
        bindArrow(KeyEvent.VK_UP, Direction.UP);
        bindArrow(KeyEvent.VK_DOWN, Direction.DOWN);
        bindArrow(KeyEvent.VK_LEFT, Direction.LEFT);
        bindArrow(KeyEvent.VK_RIGHT, Direction.RIGHT);
        bindKey(KeyEvent.VK_TAB, false, () -> {
            if (!tabHeld) {
                tabHeld = true;
                model.selectNext();
                canvas.repaint();
            }
        });
        bindKey(KeyEvent.VK_TAB, true, () -> tabHeld = false);
    }

    public void start(JFrame window) {
        window.addWindowFocusListener(new WindowAdapter() {
            @Override
            public void windowLostFocus(WindowEvent event) {
                heldDirections.clear();
                tabHeld = false;
            }
        });
        window.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent event) {
                timer.stop();
            }
        });
        window.setVisible(true);
        canvas.requestFocusInWindow();
        timer.start();
    }

    private void bindArrow(int key, Direction direction) {
        bindKey(key, false, () -> {
            if (!heldDirections.contains(direction)) {
                heldDirections.add(direction);
            }
        });
        bindKey(key, true, () -> heldDirections.remove(direction));
    }

    private void bindKey(int key, boolean release, Runnable handler) {
        KeyStroke stroke = KeyStroke.getKeyStroke(key, 0, release);
        canvas.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(stroke, stroke);
        canvas.getActionMap().put(stroke, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                handler.run();
            }
        });
    }

    private void tick() {
        Direction input = null;
        for (int index = heldDirections.size() - 1; index >= 0; index--) {
            Direction direction = heldDirections.get(index);
            if (model.selectionAllows(direction)) {
                input = direction;
                break;
            }
        }
        model.tick(canvas.getWidth(), canvas.getHeight(), input);
        canvas.repaint();
    }
}
