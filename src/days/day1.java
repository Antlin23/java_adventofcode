import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

void main() throws IOException {
    IO.println("Hello and welcome!");

    List<String> lines = Files.readAllLines(Path.of("C:\\git\\java_adventofcode\\src\\resources\\day1_input.txt"));

    List<Integer> ids = lines.stream()
            .map(Integer::parseInt)
            .toList();

    HashMap<Integer, Integer> counts = new HashMap<>();

    long result = 1;

    IO.println("Ids: " + ids);

    for (int id :ids){
        counts.put(id, counts.getOrDefault(id, 0) + 1);
    }

    IO.println("Ids med counts HashMap: " + counts);

    List<Map.Entry<Integer, Integer>> threeChosen =
            counts.entrySet()
                    .stream()
                    .sorted((a, b) -> a.getValue().compareTo(b.getValue())) // For part 1, switch a and b
                    .limit(3)
                    .toList();

    IO.println("The three chosen: " + threeChosen);

    for (Map.Entry<Integer, Integer> entry : threeChosen){
        result *= entry.getKey();
    }

    IO.println("Result: " + result);

}
