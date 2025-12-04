import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Day3Part2 {

     static void main(String[] args) throws IOException {

         long cnt = 0;

         InputStream inputStream = Day3Part2.class.getResourceAsStream("/inputday3.txt");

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
         List<Integer> positions = new ArrayList<>();

         for (int i = 0; i < string.length() - 11; i++) {
             char c = string.charAt(i);
             int digit = Character.getNumericValue(c);
             if (digit > highestNumber) {
                 highestNumber = digit;
                 highestNumberIndex = i;

             }
         }
         positions.add(highestNumberIndex);
         for (int i = 0; i < 11; i++) {
             int secondHighestNumber = 0;
             int secondHighestNumberIndex = 0;

             for (int j = positions.get(i)+1; j < string.length()-(10-i) ; j++) {
                 char c = string.charAt(j);
                 int digit = Character.getNumericValue(c);
                 if (digit > secondHighestNumber) {
                     secondHighestNumber = digit;
                     secondHighestNumberIndex = j;
                 }
             }
             positions.add(secondHighestNumberIndex);
         }

         StringBuilder number = new StringBuilder();
         for (int idx : positions) {
             number.append(string.charAt(idx));
         }
         return Long.parseLong(number.toString());

     }
}
