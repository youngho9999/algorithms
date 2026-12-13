import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {


        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        int[][] arr = new int[n][2];

        for(int i = 0; i < n ; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            arr[i][0] = Integer.parseInt(st.nextToken());
            arr[i][1] = Integer.parseInt(st.nextToken());
        }

        int totalSum = 0;

        for(int i = 1; i < n; i++) {
            totalSum += getManhattanDistance(arr[i-1][0], arr[i-1][1], arr[i][0], arr[i][1]);
        }

        int minSum = Integer.MAX_VALUE;

        for(int i = 1; i < n-1; i++) {
            int tempSum = totalSum - getManhattanDistance(arr[i-1][0],arr[i-1][1], arr[i][0], arr[i][1]) - getManhattanDistance(arr[i][0], arr[i][1], arr[i+1][0], arr[i+1][1]);
            tempSum += getManhattanDistance(arr[i-1][0], arr[i-1][1], arr[i+1][0],arr[i+1][1]);
            minSum = Math.min(minSum, tempSum);
        }

        System.out.println(minSum);
    }

    private static int getManhattanDistance(int i1, int j1, int i2, int j2) {
        return Math.abs(i1-i2)+Math.abs(j1-j2);
    }


}
