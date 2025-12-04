import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.util.List;

public class Day2 {

     static void main(String[] args) throws IOException {

         long cnt = 0;

         InputStream inputStream = Day2.class.getResourceAsStream("/inputday2.txt");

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
                     if (numberToString.length() % 2 != 0) {
                         continue;
                     }
                     int midleChar = numberToString.length() / 2;
                     String firstPart = numberToString.substring(0, midleChar);
                     String secondPart = numberToString.substring(midleChar);

                     if (firstPart.equals(secondPart)) {
                         cnt += i;
                     }
                 }
             }
             System.out.println(cnt);

         }

     }
}
