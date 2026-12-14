package l1q3;

public class Main {
    public static void main(String[] args) {
        // each shape is 9 rows tall; rows are stored separately so the shapes can be lined up
        String[] box = new String[9];
        box[0] = box[8] = "*********";
        for (int r = 1; r < 8; r++) {
            box[r] = "*       *";
        }

        String[] oval = {
            "   ***   ", " *     * ", "*       *", "*       *", "*       *",
            "*       *", "*       *", " *     * ", "   ***   "
        };

        String[] arrow = {"  *  ", " *** ", "*****", "  *  ", "  *  ", "  *  ", "  *  ", "  *  ", "  *  "};

        String[] diamond = new String[9];
        for (int r = 0; r < 9; r++) {
            int dist = Math.abs(4 - r);          // 4 at the tips, 0 in the middle row
            int inner = 2 * (4 - dist) - 1;      // spaces between the two stars
            String row = " ".repeat(dist) + "*";
            if (inner > 0) {
                row += " ".repeat(inner) + "*";
            }
            diamond[r] = row;
        }

        for (int r = 0; r < 9; r++) {
            System.out.println(box[r] + "  " + oval[r] + "  " + arrow[r] + "   " + diamond[r]);
        }
    }
}
