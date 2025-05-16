package com.example.sp_dinhtron.frontend;

import javafx.embed.swing.JFXPanel;
import javafx.scene.layout.Pane;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RubiksCube3DTest {

    private RubiksCube3D cube3D;

    @BeforeEach
    void setUp() {
        // Required to initialize JavaFX environment in tests
        new JFXPanel(); // initializes JavaFX toolkit
        cube3D = new RubiksCube3D(new Pane());
    }

    @Test
    void testSetMoveListenerAndRotateTriggersIt() {
        final boolean[] triggered = {false};
        final String[] receivedMove = {null};

        cube3D.setMoveListener(move -> {
            triggered[0] = true;
            receivedMove[0] = move;
        });

        cube3D.rotate("U");

        assertTrue(triggered[0], "Move listener should be triggered");
        assertEquals("U", receivedMove[0], "Move passed to listener should match input");
    }

    @Test
    void testGetCubieIds() {
        int[][][] ids = cube3D.getCubieIds();
        assertNotNull(ids);
        assertEquals(3, ids.length);
        assertEquals(3, ids[0].length);
        assertEquals(3, ids[0][0].length);
    }

    @Test
    void testGetCubieById_invalidId() {
        Cubie cubie = cube3D.getCubieById(999); // Should not exist
        assertNull(cubie);
    }

    @Test
    void testRotate_unknownMove() {
        final boolean[] triggered = {false};
        cube3D.setMoveListener(move -> triggered[0] = true);

        cube3D.rotate("INVALID"); // Should not crash or call listener

        assertFalse(triggered[0], "Listener should not be called for invalid move");
    }
}
