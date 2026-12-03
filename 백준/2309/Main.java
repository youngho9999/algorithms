import java.io.*;
import java.util.*;

public class Main {

    static boolean isCatched = false;

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int[] heights = new int[9];
        for (int i = 0; i < 9; i++) {
            heights[i] = Integer.parseInt(br.readLine());
        }

        int[] results = new int[7];

        recursiveComb(0,0,heights,results);
        Arrays.sort(results);

        StringBuilder sb = new StringBuilder();
        for(int h : results) {
            sb.append(h).append('\n');
        }
        System.out.print(sb);
    }

    public static void recursiveComb(int resultsIndex, int heightsIndex, int[] heights, int[] results) {
        if (resultsIndex == results.length) {
            int sum = 0;
            for (int h : results) {
                sum += h;
            }
            if (sum == 100) {
                isCatched = true;
                return;
            }
            return;
        }

        for (int i = heightsIndex; i < heights.length; i++) {
            results[resultsIndex] = heights[i];
            recursiveComb(resultsIndex + 1, i + 1, heights, results);
            if (isCatched) {
                return;
            }
        }
    }
}
