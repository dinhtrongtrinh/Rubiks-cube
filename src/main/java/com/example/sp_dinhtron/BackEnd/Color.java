// Color.java (new enum)
package com.example.sp_dinhtron.BackEnd;

public enum Color {
    WHITE("\u001B[47;30m"),
    ORANGE("\u001B[48;2;255;165;0;30m"),
    BLUE("\u001B[44;30m"),
    GREEN("\u001B[42;30m"),
    RED("\u001B[41;30m"),
    YELLOW("\u001B[43;30m"),
    RESET("\u001B[0m"),
    BLACK("\u001B[40;37m");

    private final String ansiCode;

    Color(String ansiCode) {
        this.ansiCode = ansiCode;
    }

    public String getAnsiCode() {
        return ansiCode;
    }
}