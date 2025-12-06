package aoc1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class AocPart1 {

    public static void main(String[] args) throws IOException {
        System.out.println(part1());
    }

    static int part1() throws IOException {
        int startPoint = 50;
        int zeroCount = 0;

        for (String line : Files.readAllLines(Path.of("resources/aoc1/aoc1.txt"))) {
            var rotation = Integer.parseInt(line.substring(1));

            if (line.startsWith("L")) startPoint = rotate(startPoint, -rotation);
            else startPoint = rotate(startPoint, rotation);

            if (startPoint == 0) zeroCount++;
        }

        return zeroCount;
    }

    static int rotate(int from, int count) {
        return ((from + count) % 100 + 100) % 100;
    }

}
