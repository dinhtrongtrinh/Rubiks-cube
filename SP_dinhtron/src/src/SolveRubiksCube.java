package src;

import org.w3c.dom.Notation;

public class SolveRubiksCube {
    public static Solvedcube solvedcube = new Solvedcube();
    public static void SolvingCube(RubiksCube cube) {
        while(true){
            if (cube.white[1][2].equals(Solvedcube.white[1][2]) && IsSolved(cube)) {
                break;
            }
            else{
            }

        }
    }
    private static boolean IsSolved(RubiksCube cube){
        return true;
    }

    // Rohy
    private static void WhiteFaceEdges(String notation) {

    }

    private static void YellowFaceEdges(String notation) {

    }

    private static void GreenFaceEdges(String notation) {

    }

    private static void BlueFaceEdges(String notation) {

    }

    private static void RedFaceEdges(String notation) {

    }

    private static void OrangeFaceEdges(String notation) {

    }

    // Hrany
    private static void WhiteFaceConner(String notation) {

    }

    private static void YellowFaceConner(String notation) {

    }

    private static void GreenFaceConner(String notation) {

    }

    private static void BlueFaceConner(String notation) {

    }

    private static void RedFaceConner(String notation) {

    }

    private static void OrangeFaceConner(String notation) {

    }


}
