void main() throws IOException {
    IO.println("Hello and welcome to day 3!");

    List<String> grid = Files.readAllLines(Path.of("C:\\git\\java_adventofcode\\src\\resources\\day3_input.txt"));
    
    int height = grid.size();
    int width = grid.getFirst().length();

    long count = 0;

    // Iterate through all characters to see if it is a tree
    for (int row = 0; row < grid.size(); row++) {
        for (int col = 0; col < grid.getFirst().length(); col++) {
            if(grid.get(row).charAt(col) == '#'){
                for (int size = 1;
                     size + row < height && size + col < width;
                     size++) {

                    // Check the four corners
                    if(
                        grid.get(row).charAt(col) == '#' &&
                        grid.get(row + size).charAt(col) == '#' &&
                        grid.get(row).charAt(col + size) == '#' &&
                        grid.get(row + size).charAt(col + size) == '#'
                    ){
                        count++;
                    }
                }
            }
        }
    }

    IO.println(count);
}
