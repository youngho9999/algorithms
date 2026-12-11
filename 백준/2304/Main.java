import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());

        int[][] arr = new int[n][2];
        int min = 10000;
        int max = 0;
        int maxH = 0;
        
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            arr[i][0] = Integer.parseInt(st.nextToken());
            arr[i][1] = Integer.parseInt(st.nextToken());
            min = Math.min(arr[i][0], min);
            max = Math.max(arr[i][0], max);
            maxH = Math.max(arr[i][1], maxH);
        }

        Arrays.sort(arr, (x,y) -> x[0] - y[0]);
        
        
        int tempH = arr[0][1];
        int areaSum = 0;
        
        int beforeX = arr[0][0];
        int recordedLeftHeightX = -1;
        int recordedRightHeightX = 1001;


        for (int x = 0; x < arr.length; x++) {
            if (arr[x][1] > tempH) {
                areaSum += tempH * (arr[x][0] - beforeX);
                beforeX = arr[x][0];
                tempH = arr[x][1];
            }

            if (arr[x][1] == maxH) {
                recordedLeftHeightX = arr[x][0];
                break;
            }
        }

        tempH = arr[arr.length - 1][1];
        beforeX = arr[arr.length - 1][0];
        
        for (int x = arr.length-1; x >= 0; x--) {
            if (arr[x][1] > tempH) {
                areaSum += tempH * (beforeX - arr[x][0]);
                beforeX = arr[x][0];
                tempH = arr[x][1];
            }

            if (arr[x][1] == maxH) {
                recordedRightHeightX = arr[x][0];
                break;
            }
        }

        areaSum += (recordedRightHeightX - recordedLeftHeightX + 1) * maxH;
        
        System.out.println(areaSum);
    }
}
