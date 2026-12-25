void main() throws IOException {
    IO.println("Hello and welcome to day 2!");

    String program = Files.readString(Path.of("C:\\git\\java_adventofcode\\src\\resources\\day2_input.txt"));

    IO.println(program);

    String colors = "roygbv";

    int totalDistance = 0;
    int currentColor = 0;

    int[] counts = new int[6];

    // Defines amount of each color in program
    for (char instruction : program.toCharArray()) {
        counts[colors.indexOf(instruction)]++;
    }

    IO.println(Arrays.toString(counts));

    while (true){
        int bestDistance = 0;
        int bestColor = -1;

        for (int i = 0; i < 6; i++) {

            if(counts[i] > 0){
                int distance = Math.floorMod(i - currentColor -1, 6) + 1;

                if(distance > bestDistance){
                    bestDistance = distance;
                    bestColor = i;
                }
            }

        }

        if(bestColor == -1){
            break;
        }

        totalDistance += bestDistance;

        counts[bestColor]--;

        currentColor = bestColor;
    }

    IO.println(totalDistance);
}

/* PART 1
*     for (char instruction : program.toCharArray()){
        int target = colors.indexOf(instruction);

        int distance = target - currentColor - 1;

        distance = Math.floorMod(distance, 6) + 1;

        totalDistance += distance;

        currentColor = target;
    }
* */
