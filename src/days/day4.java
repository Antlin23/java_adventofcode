void main() throws IOException {
    IO.println("Hello and welcome to day 4!");

    List<String> barcodes = Files.readAllLines(Path.of("C:\\git\\java_adventofcode\\src\\resources\\day4_input.txt"));

    int total = 0;

    for (String barcode : barcodes){

        int length = findMinimumInstructions(barcode);

        IO.println(barcode + ", " + length);

        total += length;
    }

    IO.println(total);
}

public static int findMinimumInstructions(String barcode) {
    for (int length = 1; length <= barcode.length(); length++) {

        char[] pattern = new char[length];
        Arrays.fill(pattern, '?');

        boolean valid = true;

        for (int i = 0; i < barcode.length(); i++) {
            char current = barcode.charAt(i);

            // Okända färger behöver inte kontrolleras
            if (current == '?') {
                continue;
            }

            int patternIndex = i % length;

            // Om vi inte vet färgen på denna position än
            if (pattern[patternIndex] == '?') {
                pattern[patternIndex] = current;
            }
            // Om färgen inte stämmer med tidigare positioner
            else if (pattern[patternIndex] != current) {
                valid = false;
                break;
            }
        }

        if (valid) {
            return length;
        }
    }

    return barcode.length();
}