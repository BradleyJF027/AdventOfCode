package year2026.code;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Day01 {
    public static void main (String[] args) {
        part1();
        part2();
    }

    public static void part1() {
        File inputDoc = new File("year2026/input/day01input.txt");
        int first = 0, second = 0, third = 0,
            firstKey = 0, secondKey = 0, thirdKey = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(inputDoc))) {
            String line;
            HashMap<Integer, Integer> entries = new HashMap<>();
            while ((line = reader.readLine()) != null) {
                int entry = Integer.parseInt(line);
                if (entries.containsKey(entry)) {
                    entries.put(entry, entries.get(entry) + 1);
                }
                else {
                    entries.put(entry, 1);
                }
            }
            for (Map.Entry<Integer, Integer> entry : entries.entrySet()) {
                int key = entry.getKey();
                int value = entry.getValue();

                if (value > first) {
                    third = second;
                    thirdKey = secondKey;

                    second = first;
                    secondKey = firstKey;

                    first = value;
                    firstKey = key;
                } else if (value > second) {
                    third = second;
                    thirdKey = secondKey;

                    second = value;
                    secondKey = key;
                } else if (value > third) {
                    third = value;
                    thirdKey = key;
                }
            }
            int result = firstKey * secondKey * thirdKey;
            System.out.println("Part 1 Answer");
            System.out.println("Result is " + result);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void part2() {
        File inputDoc = new File("year2026/input/day01input.txt");
        int first = Integer.MAX_VALUE, second = Integer.MAX_VALUE, third = Integer.MAX_VALUE,
            firstKey = Integer.MAX_VALUE, secondKey = Integer.MAX_VALUE, thirdKey = Integer.MAX_VALUE;

        try (BufferedReader reader = new BufferedReader(new FileReader(inputDoc))) {
            String line;
            HashMap<Integer, Integer> entries = new HashMap<>();
            while ((line = reader.readLine()) != null) {
                int entry = Integer.parseInt(line);
                if (entries.containsKey(entry)) {
                    entries.put(entry, entries.get(entry) + 1);
                }
                else {
                    entries.put(entry, 1);
                }
            }
            for (Map.Entry<Integer, Integer> entry : entries.entrySet()) {
                int key = entry.getKey();
                int value = entry.getValue();

                if (value < first) {
                    third = second;
                    thirdKey = secondKey;

                    second = first;
                    secondKey = firstKey;

                    first = value;
                    firstKey = key;
                } else if (value < second) {
                    third = second;
                    thirdKey = secondKey;

                    second = value;
                    secondKey = key;
                } else if (value < third) {
                    third = value;
                    thirdKey = key;
                }
            }
            int result = firstKey * secondKey * thirdKey;
            System.out.println("Part 2 Answer");
            System.out.println("Result is " + result);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}
