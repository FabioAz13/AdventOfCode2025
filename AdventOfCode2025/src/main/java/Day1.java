import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;

public class Day1 {

    public static void main(String[] args) throws IOException {

        var position = 50;
        var zeroCount = 0;

        InputStream inputStream = Day1.class.getResourceAsStream("/input.txt");

        if (inputStream == null) {
            throw new IllegalArgumentException("Error");
        }
        List<String> dialRotations = new BufferedReader(new InputStreamReader(inputStream))
                .lines()
                .toList();



        for (String dialRotation : dialRotations) {
            position = applyMove(position, dialRotation);
            if (position == 0) {
                zeroCount++;
            }
        }

        System.out.println(zeroCount);
    }

    static int applyMove(int pos, String instruction) {
        char direction = instruction.charAt(0);
        int value = Integer.parseInt(instruction.substring(1));

        int delta = direction == 'R' ? value : -value;

        return Math.floorMod(pos + delta, 100);
    }

}
