import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;

public class Day4 {

    static void main(String[] args) throws IOException {

        long cnt = 0;
        InputStream inputStream = Day4.class.getResourceAsStream("/inputday4.txt");

        if (inputStream == null) {
            throw new IllegalArgumentException("Error");
        }
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            List<String> lines = reader.lines().toList();

            for (int i = 0; i < lines.size(); i++) {
                if (i == 0) {
                    cnt += findPossibilitys(lines.get(i), "", lines.get(i + 1));
                } else if (i == lines.size() - 1) {
                    cnt += findPossibilitys(lines.get(i), lines.get(i - 1), "");
                } else {
                    cnt += findPossibilitys(lines.get(i), lines.get(i - 1), lines.get(i + 1));
                }
            }
            System.out.println(cnt);
        }
    }

    private static Long findPossibilitys(String mainLine, String previus, String next) {
        long lineCnt = 0;

        for (int i = 0; i < mainLine.length(); i++) {
            StringBuilder checkMainLine = new StringBuilder();
            StringBuilder checkPrevLine = new StringBuilder();
            StringBuilder checkNextLine = new StringBuilder();
            int sum = 0;
            if (mainLine.charAt(i) == '@') {
                for (int j = i - 1; j <= i + 1; j++) {

                    debug(mainLine, previus, next, j, checkPrevLine, checkMainLine, checkNextLine);

                    if (j >= 0 && j < mainLine.length()) {
                        if (mainLine.charAt(j) == '@' ) {
                            sum++;
                        }
                        if (!previus.isBlank()&&previus.charAt(j) == '@') {
                            sum++;
                        }
                        if (!next.isBlank() && next.charAt(j) == '@') {
                            sum++;
                        }
                    }
                }
            }
            else {
                continue;
            }

            if (sum <= 4 ) {
                lineCnt++;
            }
            System.out.println("###################");
            System.out.println("                    ");
            System.out.println(checkPrevLine);
            System.out.println(checkMainLine);
            System.out.println(checkNextLine);
            System.out.println("                    ");
            System.out.println("the sum is " + sum);
        }
        return lineCnt;
    }

    private static void debug(String mainLine, String previus, String next, int j, StringBuilder checkPrevLine,
                                  StringBuilder checkMainLine, StringBuilder checkNextLine) {
        if (j < 0 || j >= mainLine.length())  {
            checkPrevLine.append("|");
            checkMainLine.append("|");
            checkNextLine.append("|");
        } else {
            if(!previus.isBlank()){
                checkPrevLine.append(previus.charAt(j));
            }else {
                checkPrevLine.append("-");
            }
            checkMainLine.append(mainLine.charAt(j));

            if(!next.isBlank()){
                checkNextLine.append(next.charAt(j));
            }else {
                checkNextLine.append("-");
            }
        }
    }
}
