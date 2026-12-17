package year2026.code;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Day02 {
    public static void main (String[] args) {
        part1();
        part2();
    }

    public static void part1() {
        File inputDoc = new File("year2026/input/day02input.txt");
        try (BufferedReader reader = new BufferedReader(new FileReader(inputDoc))) {
            int program = 0, distance = -1, index = 0;
            String sequence = "roygbv";
            while ((program = reader.read()) != -1) {
                while ((char) program != sequence.charAt(index)) {
                    distance++;
                    index = (index + 1) % sequence.length();
                }
                distance++;
                index = (index + 1) % sequence.length();
            }
            System.out.println("PART 1");
            System.out.println("Distance travelled is: " + distance + "!");
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void part2() {
        File inputDoc = new File("year2026/input/day02input.txt");
        String sequence = "roygbv";
        int[] counts = new int[sequence.length()];
        try (BufferedReader reader = new BufferedReader(new FileReader(inputDoc))) {
            int program = 0;
            while ((program = reader.read()) != -1) {
                char c = Character.toLowerCase((char) program);
                int position = sequence.indexOf(c);
                if (position != -1) {
                    counts[position]++;
                }
            }
            int index = 0, distance = 0, remaining = 0;
            for (int count : counts) {
                remaining += count;
            }
            while (remaining > 0) {
                int bestIndex = -1;
                int maxDistance = 0;
                for (int i = 0; i < sequence.length(); i++) {
                    if (counts[i] == 0) {
                        continue;
                    }
                    int currentDistance = (i - index + sequence.length()) % sequence.length();
                    if (currentDistance == 0) {
                        currentDistance = 6;
                    }
                    if (currentDistance > maxDistance) {
                        maxDistance = currentDistance;
                        bestIndex = i;
                    }
                    if (maxDistance == 6) {
                        break;
                    }
                }
                distance += maxDistance;
                index = bestIndex;
                counts[bestIndex]--;
                remaining--;
            }
            System.out.println("PART 2");
            System.out.println("Distance travelled is: " + distance + "!");
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}
