import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;

public class Day3 {

     static void main(String[] args) throws IOException {

         long cnt = 0;

         InputStream inputStream = Day3.class.getResourceAsStream("/inputday3.txt");

         if (inputStream == null) {
             throw new IllegalArgumentException("Error");
         }

         try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
             List<String> lines = reader.lines().toList();
             for (String line : lines) {
               cnt +=  findHighestNumber(line);

             }
             System.out.println(cnt);

         }

     }
     private static Long findHighestNumber(String string) {
         int highestNumber = 0;
         int highestNumberIndex = 0;
         int secondHighestNumber = 0;

         for (int i = 0; i < string.length() - 1; i++) {
             char c = string.charAt(i);
             int digit = Character.getNumericValue(c);
             if (digit > highestNumber) {
                 highestNumber = digit;
                 highestNumberIndex = i;
             }
         }
         for (int i = highestNumberIndex+1; i < string.length(); i++) {
             char c = string.charAt(i);
             int digit = Character.getNumericValue(c);
             if (digit > secondHighestNumber) {
                 secondHighestNumber = digit;
             }
         }
         return (long) (highestNumber * 10L + secondHighestNumber);

     }
}
