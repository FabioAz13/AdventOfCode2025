import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;

public class Day2Part2 {

     static void main(String[] args) throws IOException {

         long cnt = 0;

         InputStream inputStream = Day2Part2.class.getResourceAsStream("/inputday2.txt");

         if (inputStream == null) {
             throw new IllegalArgumentException("Error");
         }

         try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
             List<String> lines = reader.lines().toList();
             for (String line : lines) {
                 String[] parts = line.replace(",", "").split("-");
                 long start = Long.parseLong(parts[0]);
                 long end = Long.parseLong(parts[1]);

                 for (long i = start; i <= end; i++) {
                     String numberToString = String.valueOf(i);

                     if (isRepeated(numberToString)) {
                         cnt += i;
                     }

                 }
             }
             System.out.println(cnt);

         }

     }

    private static boolean isRepeated(String value) {
        int length = value.length();
        for (int subLength = 1; subLength <= length / 2; subLength++) {
            if (length % subLength != 0) {
                continue;
            }
            String sub = value.substring(0, subLength);
            StringBuilder sb = new StringBuilder();
            int repeat = length / subLength;
            for (int i = 0; i < repeat; i++) {
                sb.append(sub);
            }
            if (sb.toString().equals(value) && repeat >= 2) {
                return true;
            }
        }
        return false;
    }
}
