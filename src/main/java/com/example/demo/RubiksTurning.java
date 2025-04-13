package com.example.demo;
/*
public class RubiksTurning {
    private static String[] Tperm = new String[]{"R", "U", "Rp", "Up", "Rp", "F", "R2", "Up", "Rp", "Up", "R", "U", "Rp", "Fp"};
    private static String[] Japerm = new String[]{"R", "U", "Rp", "Fp", "R", "U", "Rp", "Up", "Rp", "F", "R2", "Up", "Rp", "Up"};
    private static String[] Jbperm = new String[]{"L", "Up", "Rp", "U", "Lp", "U2", "R", "Up", "Rp", "U2", "R"};
    private static String[] Yperm = new String[]{"R", "Up", "Rp", "Up", "R", "U", "Rp", "Fp", "R", "U", "Rp", "Up", "Rp", "F", "R"};
    private static String[] Rperm= new String[]{"R", "Up", "Rp", "Up", "R", "U", "R", "D", "Rp", "Up", "R", "Dp", "Rp", "U2", "Rp"};

    public static void Notation(RubiksCube cube,String notation) {
        String[][] temp = new String[][]{{"idk1","idk2","idk3"},{"idk1","idk2","idk3"},{"idk1","idk2","idk3"}};
        switch (notation) {
            case "U":
                //  Výměna hroní vrstvy rohy
                temp [0][0] = cube.white[0][2];
                cube.white[0][2] = cube.white[0][0];
                cube.white[0][0] = cube.white[2][0];
                cube.white[2][0] = cube.white[2][2];
                cube.white[2][2] = temp [0][0];
                //  Výměna horní vrstvy hrany
                temp [0][0] = cube.white[0][1];
                cube.white[0][1] = cube.white[1][0];
                cube.white[1][0] = cube.white[2][1];
                cube.white[2][1] = cube.white[1][2];
                cube.white[1][2] = temp [0][0];

                // Výměna mezi vrstvma
                temp [0] = cube.orange[0];
                cube.orange [0] = cube.green[0];
                cube.green[0] = cube.red[0];
                cube.red[0] = cube.blue[0];
                cube.blue[0] = temp[0];
                break;
            case "D":
                //  Výměna hroní vrstvy rohy
                temp [0][0] = cube.yellow[0][2];
                cube.yellow[0][2] = cube.yellow[0][0];
                cube.yellow[0][0] = cube.yellow[2][0];
                cube.yellow[2][0] = cube.yellow[2][2];
                cube.yellow[2][2] = temp [0][0];
                //  Výměna horní vrstvy hrany
                temp [0][0] = cube.yellow[0][1];
                cube.yellow[0][1] = cube.yellow[1][0];
                cube.yellow[1][0] = cube.yellow[2][1];
                cube.yellow[2][1] = cube.yellow[1][2];
                cube.yellow[1][2] = temp [0][0];

                // Výměna mezi vrstvma
                temp [0] = cube.blue[2];
                cube.blue [2] = cube.red[2];
                cube.red[2] = cube.green[2];
                cube.green[2] = cube.orange[2];
                cube.orange[2] = temp[0];
                break;
            case "B":
                //Výměna hroní vrstvy
                temp [0][0] = cube.blue[0][2];
                cube.blue[0][2] = cube.blue[0][0];
                cube.blue[0][0] = cube.blue[2][0];
                cube.blue[2][0] = cube.blue[2][2];
                cube.blue[2][2] = temp [0][0];
                //  Výměna horní vrstvy hrany
                temp [0][0] = cube.blue[0][1];
                cube.blue[0][1] = cube.blue[1][0];
                cube.blue[1][0] = cube.blue[2][1];
                cube.blue[2][1] = cube.blue[1][2];
                cube.blue[1][2] = temp [0][0];

                // Výměna mezi vrstvma
                // 1.rohy
                temp [0][0] = cube.yellow[2][2];
                cube.yellow[2][2] = cube.orange[2][0];
                cube.orange[2][0] = cube.white[0][0];
                cube.white[0][0] = cube.red[0][2];
                cube.red[0][2] = temp[0][0];
                // 2.rohy
                temp [0][0] = cube.yellow[2][0];
                cube.yellow[2][0] = cube.orange[0][0];
                cube.orange[0][0] = cube.white[0][2];
                cube.white[0][2] = cube.red[2][2];
                cube.red[2][2] = temp[0][0];
                //hrany
                temp [0][0] = cube.yellow[2][1];
                cube.yellow[2][1] = cube.orange[1][0];
                cube.orange[1][0] = cube.white[0][1];
                cube.white[0][1] = cube.red[1][2];
                cube.red[1][2] = temp[0][0];
                break;
            case "F":
                //  Výměna hroní vrstvy rohy
                temp [0][0] = cube.green[0][2];
                cube.green[0][2] = cube.green[0][0];
                cube.green[0][0] = cube.green[2][0];
                cube.green[2][0] = cube.green[2][2];
                cube.green[2][2] = temp [0][0];
                //  Výměna horní vrstvy hrany
                temp [0][0] = cube.green[0][1];
                cube.green[0][1] = cube.green[1][0];
                cube.green[1][0] = cube.green[2][1];
                cube.green[2][1] = cube.green[1][2];
                cube.green[1][2] = temp [0][0];

                // Výměna mezi vrstvma
                // 1.rohy
                temp [0][0] = cube.yellow[0][2];
                cube.yellow[0][2] = cube.red[0][0];
                cube.red[0][0] = cube.white[2][0];
                cube.white[2][0] = cube.orange[2][2];
                cube.orange[2][2] = temp[0][0];
                // 2.rohy
                temp [0][0] = cube.yellow[0][0];
                cube.yellow[0][0] = cube.red[2][0];
                cube.red[2][0] = cube.white[2][2];
                cube.white[2][2] = cube.orange[0][2];
                cube.orange[0][2] = temp[0][0];
                //hrany
                temp [0][0] = cube.yellow[0][1];
                cube.yellow[0][1] = cube.red[1][0];
                cube.red[1][0] = cube.white[2][1];
                cube.white[2][1] = cube.orange[1][2];
                cube.orange[1][2] = temp[0][0];
                break;
            case "R":
                //Výměna hroní vrstvy
                temp [0][0] = cube.red[0][2];
                cube.red[0][2] = cube.red[0][0];
                cube.red[0][0] = cube.red[2][0];
                cube.red[2][0] = cube.red[2][2];
                cube.red[2][2] = temp [0][0];
                //  Výměna horní vrstvy hrany
                temp [0][0] = cube.red[0][1];
                cube.red[0][1] = cube.red[1][0];
                cube.red[1][0] = cube.red[2][1];
                cube.red[2][1] = cube.red[1][2];
                cube.red[1][2] = temp [0][0];

                // Výměna mezi vrstvma
                // 1.rohy
                temp [0][0] = cube.yellow[2][2];
                cube.yellow[2][2] = cube.blue[0][0];
                cube.blue[0][0] = cube.white[2][2];
                cube.white[2][2] = cube.green[2][2];
                cube.green[2][2] = temp[0][0];
                // 2.rohy
                temp [0][0] = cube.yellow[0][2];
                cube.yellow[0][2] = cube.blue[2][0];
                cube.blue[2][0] = cube.white[0][2];
                cube.white[0][2] = cube.green[0][2];
                cube.green[0][2] = temp[0][0];
                //hrany
                temp [0][0] = cube.yellow[1][2];
                cube.yellow[1][2] = cube.blue[1][0];
                cube.blue[1][0] = cube.white[1][2];
                cube.white[1][2] = cube.green[1][2];
                cube.green[1][2] = temp[0][0];
                break;
            case "L":
                //Výměna hroní vrstvy
                temp [0][0] = cube.orange[0][2];
                cube.orange[0][2] = cube.orange[0][0];
                cube.orange[0][0] = cube.orange[2][0];
                cube.orange[2][0] = cube.orange[2][2];
                cube.orange[2][2] = temp [0][0];
                //  Výměna horní vrstvy hrany
                temp [0][0] = cube.orange[0][1];
                cube.orange[0][1] = cube.orange[1][0];
                cube.orange[1][0] = cube.orange[2][1];
                cube.orange[2][1] = cube.orange[1][2];
                cube.orange[1][2] = temp [0][0];

                // Výměna mezi vrstvma
                // 1.rohy
                temp [0][0] = cube.yellow[2][0];
                cube.yellow[2][0] = cube.green[2][0];
                cube.green[2][0] = cube.white[2][0];
                cube.white[2][0] = cube.blue[0][2];
                cube.blue[0][2] = temp[0][0];
                // 2.rohy
                temp [0][0] = cube.yellow[0][0];
                cube.yellow[0][0] = cube.green[0][0];
                cube.green[0][0] = cube.white[0][0];
                cube.white[0][0] = cube.blue[2][2];
                cube.blue[2][2] = temp[0][0];
                //hrany
                temp [0][0] = cube.yellow[1][0];
                cube.yellow[1][0] = cube.green[1][0];
                cube.green[1][0] = cube.white[1][0];
                cube.white[1][0] = cube.blue[1][2];
                cube.blue[1][2] = temp[0][0];
                break;
            case "Up" :
                //  Výměna hroní vrstvy rohy
                temp [0][0] = cube.white[2][2];
                cube.white[2][2] = cube.white[2][0];
                cube.white[2][0] = cube.white[0][0];
                cube.white[0][0] = cube.white[0][2];
                cube.white[0][2] = temp [0][0];
                //  Výměna horní vrstvy hrany
                temp [0][0] = cube.white[1][2];
                cube.white[1][2] = cube.white[2][1];
                cube.white[2][1] = cube.white[1][0];
                cube.white[1][0] = cube.white[0][1];
                cube.white[0][1] = temp [0][0];

                // Výměna mezi vrstvma
                temp [0] = cube.blue[0];
                cube.blue [0] = cube.red[0];
                cube.red[0] = cube.green[0];
                cube.green[0] = cube.orange[0];
                cube.orange[0] = temp[0];
                break;
            case "Dp":
                //  Výměna hroní vrstvy rohy
                temp [0][0] = cube.yellow[2][2];
                cube.yellow[2][2] = cube.yellow[2][0];
                cube.yellow[2][0] = cube.yellow[0][0];
                cube.yellow[0][0] = cube.yellow[0][2];
                cube.yellow[0][2] = temp [0][0];
                //  Výměna horní vrstvy hrany
                temp [0][0] = cube.yellow[1][2];
                cube.yellow[1][2] = cube.yellow[2][1];
                cube.yellow[2][1] = cube.yellow[1][0];
                cube.yellow[1][0] = cube.yellow[0][1];
                cube.yellow[0][1] = temp [0][0];

                // Výměna mezi vrstvma
                temp [0] = cube.orange[2];
                cube.orange [2] = cube.green[2];
                cube.green[2] = cube.red[2];
                cube.red[2] = cube.blue[2];
                cube.blue[2] = temp[0];
                break;
            case "Bp":
                //  Výměna hroní vrstvy rohy
                temp [0][0] = cube.blue[2][2];
                cube.blue[2][2] = cube.blue[2][0];
                cube.blue[2][0] = cube.blue[0][0];
                cube.blue[0][0] = cube.blue[0][2];
                cube.blue[0][2] = temp [0][0];
                //  Výměna horní vrstvy hrany
                temp [0][0] = cube.blue[1][2];
                cube.blue[1][2] = cube.blue[2][1];
                cube.blue[2][1] = cube.blue[1][0];
                cube.blue[1][0] = cube.blue[0][1];
                cube.blue[0][1] = temp [0][0];

                // Výměna mezi vrstvma
                // 1.rohy
                temp [0][0] = cube.red[0][2];
                cube.red[0][2] = cube.white[0][0];
                cube.white[0][0] = cube.orange[2][0];
                cube.orange[2][0] = cube.yellow[2][2];
                cube.yellow[2][2] = temp[0][0];
                // 2.rohy
                temp [0][0] = cube.red[2][2];
                cube.red[2][2] = cube.white[0][2];
                cube.white[0][2] = cube.orange[0][0];
                cube.orange[0][0] = cube.yellow[2][0];
                cube.yellow[2][0] = temp[0][0];
                //hrany
                temp [0][0] = cube.red[1][2];
                cube.red[1][2] = cube.white[0][1];
                cube.white[0][1] = cube.orange[1][0];
                cube.orange[1][0] = cube.yellow[2][1];
                cube.yellow[2][1] = temp[0][0];
                break;
            case "Fp":
                //  Výměna hroní vrstvy rohy
                temp [0][0] = cube.green[2][2];
                cube.green[2][2] = cube.green[2][0];
                cube.green[2][0] = cube.green[0][0];
                cube.green[0][0] = cube.green[0][2];
                cube.green[0][2] = temp [0][0];
                //  Výměna horní vrstvy hrany
                temp [0][0] = cube.green[1][2];
                cube.green[1][2] = cube.green[2][1];
                cube.green[2][1] = cube.green[1][0];
                cube.green[1][0] = cube.green[0][1];
                cube.green[0][1] = temp [0][0];

                // Výměna mezi vrstvma
                // 1.rohy
                temp [0][0] = cube.orange[2][2];
                cube.orange[2][2] = cube.white[2][0];
                cube.white[2][0] = cube.red[0][0];
                cube.red[0][0] = cube.yellow[0][2];
                cube.yellow[0][2] = temp[0][0];
                // 2.rohy
                temp [0][0] = cube.orange[0][2];
                cube.orange[0][2] = cube.white[2][2];
                cube.white[2][2] = cube.red[2][0];
                cube.red[2][0] = cube.yellow[0][0];
                cube.yellow[0][0] = temp[0][0];
                //hrany
                temp [0][0] = cube.orange[1][2];
                cube.orange[1][2] = cube.white[2][1];
                cube.white[2][1] = cube.red[1][0];
                cube.red[1][0] = cube.yellow[0][1];
                cube.yellow[0][1] = temp[0][0];
                break;
            case "Rp":
                temp [0][0] = cube.red[2][2];
                cube.red[2][2] = cube.red[2][0];
                cube.red[2][0] = cube.red[0][0];
                cube.red[0][0] = cube.red[0][2];
                cube.red[0][2] = temp [0][0];
                //  Výměna horní vrstvy hrany
                temp [0][0] = cube.red[1][2];
                cube.red[1][2] = cube.red[2][1];
                cube.red[2][1] = cube.red[1][0];
                cube.red[1][0] = cube.red[0][1];
                cube.red[0][1] = temp [0][0];

                // Výměna mezi vrstvma
                // 1.rohy
                temp [0][0] = cube.yellow[0][2];
                cube.yellow[0][2] = cube.green[0][2];
                cube.green[0][2] = cube.white[0][2];
                cube.white[0][2] = cube.blue[2][0];
                cube.blue[2][0] = temp[0][0];
                // 2.rohy
                temp [0][0] = cube.yellow[2][2];
                cube.yellow[2][2] = cube.green[2][2];
                cube.green[2][2] = cube.white[2][2];
                cube.white[2][2] = cube.blue[0][0];
                cube.blue[0][0] = temp[0][0];
                //hrany
                temp [0][0] = cube.yellow[1][2];
                cube.yellow[1][2] = cube.green[1][2];
                cube.green[1][2] = cube.white[1][2];
                cube.white[1][2] = cube.blue[1][0];
                cube.blue[1][0] = temp[0][0];
                break;
            case "Lp":
                //Výměna hroní vrstvy
                temp [0][0] = cube.orange[2][2];
                cube.orange[2][2] = cube.orange[2][0];
                cube.orange[2][0] = cube.orange[0][0];
                cube.orange[0][0] = cube.orange[0][2];
                cube.orange[0][2] = temp [0][0];
                //  Výměna horní vrstvy hrany
                temp [0][0] = cube.orange[1][2];
                cube.orange[1][2] = cube.orange[2][1];
                cube.orange[2][1] = cube.orange[1][0];
                cube.orange[1][0] = cube.orange[0][1];
                cube.orange[0][1] = temp [0][0];

                // Výměna mezi vrstvma
                // 1.rohy
                temp [0][0] = cube.yellow[0][0];
                cube.yellow[0][0] = cube.blue[2][2];
                cube.blue[2][2] = cube.white[0][0];
                cube.white[0][0] = cube.green[0][0];
                cube.green[0][0] = temp[0][0];
                // 2.rohy
                temp [0][0] = cube.yellow[2][0];
                cube.yellow[2][0] = cube.blue[0][2];
                cube.blue[0][2] = cube.white[2][0];
                cube.white[2][0] = cube.green[2][0];
                cube.green[2][0] = temp[0][0];
                //hrany
                temp [0][0] = cube.yellow[1][0];
                cube.yellow[1][0] = cube.blue[1][2];
                cube.blue[1][2] = cube.white[1][0];
                cube.white[1][0] = cube.green[1][0];
                cube.green[1][0] = temp[0][0];
                break;
            // Jsem línej, napsal jsem to rekuzí!!!
            case "U2":
                cube.Notation("U");
                cube.Notation("U");
                break;
            case "D2":
                cube.Notation("D");
                cube.Notation("D");
                break;
            case "B2":
                cube.Notation("B");
                cube.Notation("B");
                break;
            case "F2":
                cube.Notation("F");
                cube.Notation("F");
                break;
            case "R2":
                cube.Notation("R");
                cube.Notation("R");
                break;
            case "L2":
                cube.Notation("L");
                cube.Notation("L");
                break;
            case "x":
                temp [0][0] = cube.red[0][2];
                cube.red[0][2] = cube.red[0][0];
                cube.red[0][0] = cube.red[2][0];
                cube.red[2][0] = cube.red[2][2];
                cube.red[2][2] = temp [0][0];
                //  Výměna horní vrstvy hrany
                temp [0][0] = cube.red[0][1];
                cube.red[0][1] = cube.red[1][0];
                cube.red[1][0] = cube.red[2][1];
                cube.red[2][1] = cube.red[1][2];
                cube.red[1][2] = temp [0][0];

                temp [0][0] = cube.orange[2][2];
                cube.orange[2][2] = cube.orange[2][0];
                cube.orange[2][0] = cube.orange[0][0];
                cube.orange[0][0] = cube.orange[0][2];
                cube.orange[0][2] = temp [0][0];
                //  Výměna horní vrstvy hrany
                temp [0][0] = cube.orange[1][2];
                cube.orange[1][2] = cube.orange[2][1];
                cube.orange[2][1] = cube.orange[1][0];
                cube.orange[1][0] = cube.orange[0][1];
                cube.orange[0][1] = temp [0][0];

                temp[0][0] = cube.white[2][2];
                cube.white[2][2] = cube.white[0][0];
                cube.white[0][0] = temp [0][0];
                temp [0][0] = cube.white[0][2];
                cube.white[0][2] = cube.white[2][0];
                cube.white[2][0] = temp [0][0];

                temp[0][0] = cube.white[0][1];
                cube.white[0][1] = cube.white[2][1];
                cube.white[2][1] = temp [0][0];
                temp [0][0] = cube.white[1][2];
                cube.white[1][2] = cube.white[1][0];
                cube.white[1][0] = temp [0][0];

                temp[0][0] = cube.blue[2][2];
                cube.blue[2][2] = cube.blue[0][0];
                cube.blue[0][0] = temp [0][0];
                temp [0][0] = cube.blue[0][2];
                cube.blue[0][2] = cube.blue[2][0];
                cube.blue[2][0] = temp [0][0];

                temp[0][0] = cube.blue[0][1];
                cube.blue[0][1] = cube.blue[2][1];
                cube.blue[2][1] = temp [0][0];
                temp [0][0] = cube.blue[1][2];
                cube.blue[1][2] = cube.blue[1][0];
                cube.blue[1][0] = temp [0][0];

                temp = cube.white;
                cube.white = cube.green;
                cube.green = cube.yellow;
                cube.yellow = cube.blue;
                cube.blue =  temp;
                break;
            case "y":
                //  Výměna hroní vrstvy rohy
                temp [0][0] = cube.white[0][2];
                cube.white[0][2] = cube.white[0][0];
                cube.white[0][0] = cube.white[2][0];
                cube.white[2][0] = cube.white[2][2];
                cube.white[2][2] = temp [0][0];
                //  Výměna horní vrstvy hrany
                temp [0][0] = cube.white[0][1];
                cube.white[0][1] = cube.white[1][0];
                cube.white[1][0] = cube.white[2][1];
                cube.white[2][1] = cube.white[1][2];
                cube.white[1][2] = temp [0][0];

                //  Výměna hroní vrstvy rohy
                temp [0][0] = cube.yellow[2][2];
                cube.yellow[2][2] = cube.yellow[2][0];
                cube.yellow[2][0] = cube.yellow[0][0];
                cube.yellow[0][0] = cube.yellow[0][2];
                cube.yellow[0][2] = temp [0][0];
                //  Výměna horní vrstvy hrany
                temp [0][0] = cube.yellow[1][2];
                cube.yellow[1][2] = cube.yellow[2][1];
                cube.yellow[2][1] = cube.yellow[1][0];
                cube.yellow[1][0] = cube.yellow[0][1];
                cube.yellow[0][1] = temp [0][0];

                temp = cube.green;
                cube.green = cube.red;
                cube.red = cube.blue;
                cube.blue = cube.orange;
                cube.orange =  temp;
                break;
            case "z":
                temp [0][0] = cube.green[0][2];
                cube.green[0][2] = cube.green[0][0];
                cube.green[0][0] = cube.green[2][0];
                cube.green[2][0] = cube.green[2][2];
                cube.green[2][2] = temp [0][0];
                //  Výměna horní vrstvy hrany
                temp [0][0] = cube.green[0][1];
                cube.green[0][1] = cube.green[1][0];
                cube.green[1][0] = cube.green[2][1];
                cube.green[2][1] = cube.green[1][2];
                cube.green[1][2] = temp [0][0];

                temp [0][0] = cube.orange[0][2];
                cube.orange[0][2] = cube.orange[0][0];
                cube.orange[0][0] = cube.orange[2][0];
                cube.orange[2][0] = cube.orange[2][2];
                cube.orange[2][2] = temp [0][0];
                //  Výměna horní vrstvy hrany
                temp [0][0] = cube.orange[0][1];
                cube.orange[0][1] = cube.orange[1][0];
                cube.orange[1][0] = cube.orange[2][1];
                cube.orange[2][1] = cube.orange[1][2];
                cube.orange[1][2] = temp [0][0];

                temp [0][0] = cube.red[0][2];
                cube.red[0][2] = cube.red[0][0];
                cube.red[0][0] = cube.red[2][0];
                cube.red[2][0] = cube.red[2][2];
                cube.red[2][2] = temp [0][0];
                //  Výměna horní vrstvy hrany
                temp [0][0] = cube.red[0][1];
                cube.red[0][1] = cube.red[1][0];
                cube.red[1][0] = cube.red[2][1];
                cube.red[2][1] = cube.red[1][2];
                cube.red[1][2] = temp [0][0];

                temp [0][0] = cube.white[0][2];
                cube.white[0][2] = cube.white[0][0];
                cube.white[0][0] = cube.white[2][0];
                cube.white[2][0] = cube.white[2][2];
                cube.white[2][2] = temp [0][0];
                //  Výměna horní vrstvy hrany
                temp [0][0] = cube.white[0][1];
                cube.white[0][1] = cube.white[1][0];
                cube.white[1][0] = cube.white[2][1];
                cube.white[2][1] = cube.white[1][2];
                cube.white[1][2] = temp [0][0];

                temp [0][0] = cube.yellow[0][2];
                cube.yellow[0][2] = cube.yellow[0][0];
                cube.yellow[0][0] = cube.yellow[2][0];
                cube.yellow[2][0] = cube.yellow[2][2];
                cube.yellow[2][2] = temp [0][0];
                //  Výměna horní vrstvy hrany
                temp [0][0] = cube.yellow[0][1];
                cube.yellow[0][1] = cube.yellow[1][0];
                cube.yellow[1][0] = cube.yellow[2][1];
                cube.yellow[2][1] = cube.yellow[1][2];
                cube.yellow[1][2] = temp [0][0];

                temp [0][0] = cube.blue[2][2];
                cube.blue[2][2] = cube.blue[2][0];
                cube.blue[2][0] = cube.blue[0][0];
                cube.blue[0][0] = cube.blue[0][2];
                cube.blue[0][2] = temp [0][0];
                //  Výměna horní vrstvy hrany
                temp [0][0] = cube.blue[1][2];
                cube.blue[1][2] = cube.blue[2][1];
                cube.blue[2][1] = cube.blue[1][0];
                cube.blue[1][0] = cube.blue[0][1];
                cube.blue[0][1] = temp [0][0];

                temp = cube.white;
                cube.white = cube.orange;
                cube.orange = cube.yellow;
                cube.yellow = cube.red;
                cube.red =  temp;
                break;
            case "Tperm":
                for (String s : Tperm) {
                    cube.Notation(s);
                }
                break;
            case "Japerm":
                for (String s : Japerm) {
                    cube.Notation(s);
                }
                break;
            case "Jbperm":
                for (String s : Jbperm) {
                    cube.Notation(s);
                }
                break;
            case "Yperm":
                for (String s : Yperm) {
                    cube.Notation(s);
                }
                break;
            case "Rperm":
                for (String s : Rperm) {
                    cube.Notation(s);
                }
                break;
            // vše udělám rekurzí!
            case "r":
                cube.Notation("x");
                cube.Notation("L");
                break;
            case "l":
                cube.Notation("x");
                cube.Notation("x");
                cube.Notation("x");
                cube.Notation("R");
                break;
            case "u":
                cube.Notation("y");
                cube.Notation("D");
                break;
            case "d":
                cube.Notation("y");
                cube.Notation("y");
                cube.Notation("y");
                cube.Notation("U");
                break;
            case "b":
               cube.Notation("z");
               cube.Notation("z");
               cube.Notation("z");
               cube.Notation("F");
                break;
            case "f":
                cube.Notation("z");
                cube.Notation("B");
                break;
            case "rp":
                cube.Notation("r");
                cube.Notation("r");
                cube.Notation("r");
                break;
            case "lp":
                cube.Notation("l");
                cube.Notation("l");
                cube.Notation("l");
                break;
            case "up":
                cube.Notation("u");
                cube.Notation("u");
                cube.Notation("u");
                break;
            case "dp":
                cube.Notation("d");
                cube.Notation("d");
                cube.Notation("d");
                break;
            case "bp":
                cube.Notation("b");
                cube.Notation("b");
                cube.Notation("b");
                break;
            case "fp":
               cube.Notation("f");
               cube.Notation("f");
               cube.Notation("f");
                break;



        }
    }



}
*/