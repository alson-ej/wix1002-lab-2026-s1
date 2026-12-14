package l1q4;

/** L1Q4 (console version): horizontal bar chart, one '#' for every RM100. */
public class Main {
    public static void main(String[] args) {
        String[][] table = {
            {"January 2016", "2500"}, {"February 2016", "1600"}, {"March 2016", "2000"},
            {"April 2016", "2700"}, {"May 2016", "3200"}, {"Jun 2016", "800"}
        };

        System.out.println("Total Sales of Product A");
        System.out.println("------------------------");
        for (String[] row : table) {
            int amount = Integer.parseInt(row[1]);
            StringBuilder bar = new StringBuilder();
            for (int k = 0; k < amount / 100; k++) {
                bar.append('#');
            }
            System.out.println(String.format("%13s |", row[0]) + bar + " (" + amount + ")");
        }
    }
}
