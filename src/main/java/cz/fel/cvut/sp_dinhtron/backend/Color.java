package cz.fel.cvut.sp_dinhtron.backend;

/**
 * Enum representing different colors with their corresponding ANSI escape codes.
 * These codes are used to color console output.
 */
public enum Color {
    // White color with black text
    WHITE("\u001B[47;30m"),

    // Orange color (using 8-bit RGB mode) with black text
    ORANGE("\u001B[48;2;255;165;0;30m"),

    // Blue background with black text
    BLUE("\u001B[44;30m"),

    // Green background with black text
    GREEN("\u001B[42;30m"),

    // Red background with black text
    RED("\u001B[41;30m"),

    // Yellow background with black text
    YELLOW("\u001B[43;30m"),

    // Resets all colors and styles to default
    RESET("\u001B[0m"),

    // Black background with white text
    BLACK("\u001B[40;37m");

    // The ANSI escape code for this color
    private final String ansiCode;

    /**
     * Constructor for Color enum.
     * @param ansiCode The ANSI escape code for this color
     */
    Color(String ansiCode) {
        this.ansiCode = ansiCode;
    }

    /**
     * Gets the ANSI escape code for this color.
     * @return The ANSI escape code string
     */
    public String getAnsiCode() {
        return ansiCode;
    }
}