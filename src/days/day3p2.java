
record Point(int row, int col) {}

void main() throws IOException {
    IO.println("Hello and welcome to day 3 part 2!");

    List<String> grid = Files.readAllLines(Path.of("C:\\git\\java_adventofcode\\src\\resources\\day3_input.txt"));

    List<Point> trees = new ArrayList<>();

    int height = grid.size();
    int width = grid.getFirst().length();

    for (int row = 0; row < grid.size(); row++) {
        for (int col = 0; col < grid.getFirst().length(); col++) {
            if(grid.get(row).charAt(col) == '#'){
                trees.add(new Point(row, col));
            }
        }
    }

    int count = 0;

    for (int i = 0; i < trees.size(); i++) {
        for (int j = 1 + i; j < trees.size(); j++) {

            // Gets two trees
            Point a = trees.get(i);
            Point b = trees.get(j);

            // Counts the vectors between them
            int dx = b.col - a.col;
            int dy = b.row - a.row;

            // Tests the rotation for both ways
            for (int sign : new int[]{1, -1}){

                // Räkna ut de två andra hörnen
                int row1 = a.row() + sign * dx;
                int col1 = a.col() - sign * dy;

                int row2 = b.row() + sign * dx;
                int col2 = b.col() - sign * dy;

                // Kontrollera att hörnen ligger inom kartan
                if (
                        row1 < 0 || row1 >= height ||
                                col1 < 0 || col1 >= width ||
                                row2 < 0 || row2 >= height ||
                                col2 < 0 || col2 >= width
                ) {
                    continue;
                }

                // Kontrollera att båda positionerna innehåller träd
                if (
                        grid.get(row1).charAt(col1) == '#' &&
                                grid.get(row2).charAt(col2) == '#'
                ) {
                    count++;
                }
            }
        }
    }
    // Varje kvadrat räknas fyra gånger
    long result = count / 4;

    System.out.println(result);
}