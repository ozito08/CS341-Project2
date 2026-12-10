package gameworld;

import gameworld.model.Direction;
import gameworld.model.SpriteType;
import gameworld.model.Type_A_GameObject;
import gameworld.model.Type_B_GameObject;
import gameworld.model.Type_C_GameObject;
import gameworld.model.Type_D_GameObject;
import gameworld.model.WorldModel;
import gameworld.model.WorldModel.SpriteState;
import gameworld.view.SpriteAtlas;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WorldModelTest {
    private static final int WIDTH = 220;
    private static final int HEIGHT = 220;

    private SpriteAtlas atlas;
    private WorldModel model;

    @BeforeEach
    void createWorld() {
        atlas = new SpriteAtlas();
        model = new WorldModel(List.of(
                new Type_A_GameObject(20, 20),
                new Type_B_GameObject(20, 20),
                new Type_C_GameObject(20, 20),
                new Type_D_GameObject(20, 20)), atlas);
    }

    @Test
    void selectionStartsAtAAndWrapsAfterD() {
        for (SpriteType type : List.of(SpriteType.A, SpriteType.B, SpriteType.C,
                SpriteType.D, SpriteType.A)) {
            assertEquals(type, model.sprites().get(model.selectionIndex()).type());
            model.selectNext();
        }
    }

    @Test
    void selectedARequiresVerticalInputAndResumesVerticalPatrolAfterDeselecting() {
        model.tick(WIDTH, HEIGHT, null);
        model.tick(WIDTH, HEIGHT, Direction.LEFT);
        assertEquals(new SpriteState(SpriteType.A, 20, 20, Direction.DOWN), state(0));

        model.tick(WIDTH, HEIGHT, Direction.UP);
        assertEquals(new SpriteState(SpriteType.A, 20, 14, Direction.UP), state(0));

        model.selectNext();
        model.tick(WIDTH, HEIGHT, null);
        assertEquals(new SpriteState(SpriteType.A, 20, 17, Direction.DOWN), state(0));
    }

    @Test
    void deselectedABouncesAtTopAndBottom() {
        model.selectNext();
        List<Direction> legs = observedLegs(0, 70);
        assertEquals(List.of(Direction.DOWN, Direction.UP, Direction.DOWN), legs);
        assertEquals(20, state(0).x());
    }

    @Test
    void deselectedBPatrolsAllFourDirectionsInOrder() {
        assertEquals(List.of(Direction.RIGHT, Direction.DOWN, Direction.LEFT,
                Direction.UP, Direction.RIGHT), observedLegs(1, 80));
    }

    @Test
    void selectedBMovesInAllFourDirectionsAndStopsWithoutInput() {
        model.selectNext();
        checkFourWayMovement(1, SpriteType.B);
    }

    @Test
    void selectedCRejectsVerticalInputAndResumesHorizontalPatrol() {
        model.selectNext();
        model.selectNext();
        model.tick(WIDTH, HEIGHT, Direction.DOWN);
        assertEquals(new SpriteState(SpriteType.C, 20, 20, Direction.RIGHT), state(2));
        model.tick(WIDTH, HEIGHT, Direction.LEFT);
        assertEquals(new SpriteState(SpriteType.C, 14, 20, Direction.LEFT), state(2));

        model.selectNext();
        assertEquals(List.of(Direction.RIGHT, Direction.LEFT, Direction.RIGHT),
                observedLegs(2, 76));
        assertEquals(20, state(2).y());
    }

    @Test
    void dRemainsIdleWhenDeselectedAndAcceptsAllFourDirectionsWhenSelected() {
        model.tick(WIDTH, HEIGHT, Direction.DOWN);
        assertEquals(new SpriteState(SpriteType.D, 20, 20, Direction.UP), state(3));
        model.selectNext();
        model.selectNext();
        model.selectNext();
        checkFourWayMovement(3, SpriteType.D);

        SpriteState last = state(3);
        model.selectNext();
        model.tick(WIDTH, HEIGHT, Direction.DOWN);
        assertEquals(last, state(3));
    }

    @Test
    void spritesStayInBoundsThroughMovesTurnsAndResizing() {
        for (int tick = 0; tick < 200; tick++) {
            if (tick % 50 == 0) {
                model.selectNext();
            }
            int width = WIDTH + tick % 17;
            int height = HEIGHT + tick % 13;
            model.tick(width, height, Direction.values()[tick % 4]);
            for (SpriteState sprite : model.sprites()) {
                var size = atlas.sizeOf(sprite.type(), sprite.facing());
                assertTrue(sprite.x() >= 0 && sprite.x() + size.width() <= width);
                assertTrue(sprite.y() >= 0 && sprite.y() + size.height() <= height);
            }
        }
        model.tick(0, 0, Direction.DOWN);
        for (SpriteState sprite : model.sprites()) {
            assertEquals(0, sprite.x());
            assertEquals(0, sprite.y());
        }
    }

    private SpriteState state(int index) {
        return model.sprites().get(index);
    }

    private List<Direction> observedLegs(int index, int ticks) {
        List<Direction> legs = new ArrayList<>();
        for (int tick = 0; tick < ticks; tick++) {
            model.tick(WIDTH, HEIGHT, null);
            Direction facing = state(index).facing();
            if (legs.isEmpty() || legs.get(legs.size() - 1) != facing) {
                legs.add(facing);
            }
        }
        return legs;
    }

    private void checkFourWayMovement(int index, SpriteType type) {
        model.tick(WIDTH, HEIGHT, Direction.UP);
        assertEquals(new SpriteState(type, 20, 14, Direction.UP), state(index));
        model.tick(WIDTH, HEIGHT, Direction.RIGHT);
        assertEquals(new SpriteState(type, 26, 14, Direction.RIGHT), state(index));
        model.tick(WIDTH, HEIGHT, Direction.DOWN);
        assertEquals(new SpriteState(type, 26, 20, Direction.DOWN), state(index));
        model.tick(WIDTH, HEIGHT, Direction.LEFT);
        assertEquals(new SpriteState(type, 20, 20, Direction.LEFT), state(index));
        model.tick(WIDTH, HEIGHT, null);
        assertEquals(new SpriteState(type, 20, 20, Direction.LEFT), state(index));
    }
}
