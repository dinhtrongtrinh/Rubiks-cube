package com.example.demo;

public class  RubiksCube {
    public static final String RESET = "\u001B[0m";
    public static final String WHITE_BG = "\u001B[47;30m";
    public static final String ORANGE_BG = "\u001B[48;2;255;165;0;30m";
    public static final String BLUE_BG = "\u001B[44;30m";
    public static final String GREEN_BG = "\u001B[42;30m";
    public static final String RED_BG = "\u001B[41;30m";
    public static final String YELLOW_BG = "\u001B[43;30m";

    public String[][] white, orange, blue, red, green, yellow;

    public RubiksCube() {
        SolvedCube();
    }

    public void SolvedCube() {
        white = new String[][]{
                {WHITE_BG + "Ac" + RESET, WHITE_BG + "Ae" + RESET, WHITE_BG + "Bc" + RESET},
                {WHITE_BG + "De" + RESET, WHITE_BG + "Wm" + RESET, WHITE_BG + "Be" + RESET},
                {WHITE_BG + "Dc" + RESET, WHITE_BG + "Ce" + RESET, WHITE_BG + "Cc" + RESET}
        };

        orange = new String[][]{
                {ORANGE_BG + "Ec" + RESET, ORANGE_BG + "Ee" + RESET, ORANGE_BG + "Fc" + RESET},
                {ORANGE_BG + "He" + RESET, ORANGE_BG + "Om" + RESET, ORANGE_BG + "Fe" + RESET},
                {ORANGE_BG + "Hc" + RESET, ORANGE_BG + "Ge" + RESET, ORANGE_BG + "Gc" + RESET}
        };

        blue = new String[][]{
                {BLUE_BG + "Qc" + RESET, BLUE_BG + "Qe" + RESET, BLUE_BG + "Rc" + RESET},
                {BLUE_BG + "Te" + RESET, BLUE_BG + "Bm" + RESET, BLUE_BG + "Re" + RESET},
                {BLUE_BG + "Tc" + RESET, BLUE_BG + "Se" + RESET, BLUE_BG + "Sc" + RESET}
        };

        red = new String[][]{
                {RED_BG + "Mc" + RESET, RED_BG + "Me" + RESET, RED_BG + "Nc" + RESET},
                {RED_BG + "Pe" + RESET, RED_BG + "Rm" + RESET, RED_BG + "Ne" + RESET},
                {RED_BG + "Pc" + RESET, RED_BG + "Oe" + RESET, RED_BG + "Oc" + RESET}
        };

        green = new String[][]{
                {GREEN_BG + "Ic" + RESET, GREEN_BG + "Ie" + RESET, GREEN_BG + "Jc" + RESET},
                {GREEN_BG + "Le" + RESET, GREEN_BG + "Gm" + RESET, GREEN_BG + "Je" + RESET},
                {GREEN_BG + "Lc" + RESET, GREEN_BG + "Ke" + RESET, GREEN_BG + "Kc" + RESET}
        };

        yellow = new String[][]{
                {YELLOW_BG + "Uc" + RESET, YELLOW_BG + "Ue" + RESET, YELLOW_BG + "Vc" + RESET},
                {YELLOW_BG + "Xe" + RESET, YELLOW_BG + "Ym" + RESET, YELLOW_BG + "Ve" + RESET},
                {YELLOW_BG + "Xc" + RESET, YELLOW_BG + "We" + RESET, YELLOW_BG + "Wc" + RESET}
        };
    }
    public void pritntRubiksCube() {
        for  (int i = 0; i < white.length; i++) {
            System.out.print("           " +  white[i][0] + " ");
            System.out.print(white[i][1] + " ");
            System.out.print(white[i][2] + "\n");
        }
        System.out.println();
        for (int u = 0; u < orange.length; u++) {
            System.out.print(orange[u][0]  + " " + orange[u][1] + " " + orange[u][2]);
            System.out.print("   " + green[u][0]  + " " + green[u][1] + " " + green[u][2]);
            System.out.print("   " + red[u][0] + " " + red[u][1] + " " + red[u][2]);
            System.out.print("   " + blue[u][0] + " " + blue[u][1] + " " + blue[u][2] + "\n");
        }
        System.out.println();
        for  (int e = 0; e < white.length; e++) {
            System.out.print("           " +  yellow[e][0] + " ");
            System.out.print(yellow[e][1] + " ");
            System.out.print(yellow[e][2] + "\n");
        }

    }
    public void Notation(String notation) {
        RubiksTurning.Notation(this,notation);
    }
    public void Scramble (){
        ScrambleRubikscube.Scramble(this);
    }



}


