import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;

public class Day1Part2 {


    public static void main(String[] args){

        var position = 50;
        var zeroCount = 0;
        var previusPos = 0;

        InputStream inputStream = Day1.class.getResourceAsStream("/input.txt");

        if (inputStream == null) {
            throw new IllegalArgumentException("Error");
        }
        List<String> dialRotations = new BufferedReader(new InputStreamReader(inputStream))
                .lines()
                .toList();


        for (String dialRotation : dialRotations) {
            var remainingMoves = 0 ;
            var moves = Integer.parseInt(dialRotation.substring(1)) ;
            var direction = dialRotation.charAt(0);
            var fullRotation = 0;

            previusPos = position;

            if (moves >= 100) {

                 fullRotation = Math.abs(moves) / 100;
                 zeroCount += fullRotation;
                 remainingMoves = moves % 100;
                 moves = remainingMoves;
            }

                position = applyMove(position, direction,moves);

                if (dialRotation.charAt(0) == 'R' && previusPos > position && previusPos != 0) {
                    zeroCount++;
                } else if (dialRotation.charAt(0) == 'L' && previusPos < position && previusPos != 0) {
                    zeroCount++;
                }else if (position == 0 && previusPos !=0)
                {
                    zeroCount++;
                }

            System.out.println("LastPos= " + previusPos + " Instr= " + dialRotation +" new Pos=" + position+  " ZeroCount="+ zeroCount + " fullRotations=" + fullRotation);

        }

        System.out.println(zeroCount);
    }

    static int applyMove(int pos, Character direction , int moves ) {
        int delta = direction == 'R' ? moves : -moves;
        return Math.floorMod(pos + delta, 100);
    }




}