package com.example.sp_dinhtron.backend;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RubiksCubeTest {

    private RubiksCube cube;

    @BeforeEach
    void setUp() {
        cube = new RubiksCube();
    }

    @Test
    void isSolved_initialCubeShouldBeSolved() {
        assertTrue(cube.isSolved(), "New cube should be in solved state");
    }

    @Test
    void isSolved_afterRotationShouldBeUnsolved() {
        cube.rotate("U"); // Provedeme libovolný tah
        assertFalse(cube.isSolved(), "Cube should not be solved after rotation");
    }

    @Test
    void rotate_shouldChangeCubeState() {
        String originalCenter = cube.getWhite().getPiece(1, 1).getLabel();
        cube.rotate("U");
        String newCenter = cube.getWhite().getPiece(1, 1).getLabel();
        assertEquals(originalCenter, newCenter, "Center label should remain same after rotation");
        // Měníme ale i jiné části, např. okraj
        String originalEdge = cube.getWhite().getPiece(0, 1).getLabel();
        cube.rotate("U");
        String changedEdge = cube.getWhite().getPiece(0, 1).getLabel();
        assertNotEquals(originalEdge, changedEdge, "Edge should change after rotation");
    }

    @Test
    void scramble_shouldNotBeSolved() {
        cube.scramble();
        assertFalse(cube.isSolved(), "Scrambled cube should not be solved");
    }

    @Test
    void print_shouldNotThrow() {
        assertDoesNotThrow(() -> cube.print(), "Print method should not throw any exceptions");
    }
}
