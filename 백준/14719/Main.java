import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {


        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int h = Integer.parseInt(st.nextToken());
        int w = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());


        int[] water = new int[w];
        int[] leftMax = new int[w];
        int[] rightMax = new int[w];



        for(int i = 0; i < w; i++) {
            water[i] = Integer.parseInt(st.nextToken());
        }


        leftMax[0] = water[0];

        for(int i = 1; i < w; i++) {
            leftMax[i] = Math.max(leftMax[i-1], water[i]);
        }

        rightMax[w-1] = water[w-1];

        for(int i = w-2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i+1], water[i]);
        }

        int ans = 0;

        for(int i = 0; i < w; i++) {
            int tempMaxHeight = Math.min(leftMax[i],rightMax[i]);

            if(tempMaxHeight > water[i])
                ans += tempMaxHeight - water[i];

        }

        System.out.println(ans);


    }



}
