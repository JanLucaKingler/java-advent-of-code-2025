package day1.java;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Day1Part2 {

    void main() throws FileNotFoundException {
        Scanner scanner = new Scanner(new File("inputs/day1/day1.txt"));
        int start = 50;
        int count = 0;
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            int direction = 1;
            if (line.charAt(0) == 'L') {
                direction = -1;
            }
            int change = Integer.parseInt(line.substring(1));
            for (int i = 0; i < change; i++) {
                start += direction;
                if (start % 100 == 0) {
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}