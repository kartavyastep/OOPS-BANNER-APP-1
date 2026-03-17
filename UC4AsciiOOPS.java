public class UC4AsciiOOPS {

    public static void main(String[] args) {

        // Create array to store all 7 banner lines
        String[] banner = {

            String.join("  ",
                    " ***** ",
                    " ***** ",
                    "****** ",
                    " ***** "),

            String.join("  ",
                    "*     *",
                    "*     *",
                    "*     *",
                    "*     *"),

            String.join("  ",
                    "*     *",
                    "*     *",
                    "*     *",
                    "*      "),

            String.join("  ",
                    "*     *",
                    "*     *",
                    "****** ",
                    " ***** "),

            String.join("  ",
                    "*     *",
                    "*     *",
                    "*      ",
                    "      *"),

            String.join("  ",
                    "*     *",
                    "*     *",
                    "*      ",
                    "*     *"),

            String.join("  ",
                    " ***** ",
                    " ***** ",
                    "*      ",
                    " ***** ")
        };

        // Enhanced for-loop to print banner
        for (String line : banner) {
            System.out.println(line);
        }
    }
}

