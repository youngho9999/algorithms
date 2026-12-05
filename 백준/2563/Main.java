import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        boolean[][] map = new boolean[100][100];

        for(int k = 0 ; k < n ; k++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int i = Integer.parseInt(st.nextToken());
            int j = Integer.parseInt(st.nextToken());
            colorMap(i,j,map);
        }

        int ans = 0;

        for(int i = 0; i < 100; i++) {
            for(int j = 0; j < 100; j++) {
                if(map[i][j]) {
                    ans++;
                }
            }
        }
        System.out.println(ans);
    }

    private static void colorMap(int initialI, int initialJ, boolean[][] map) {
        for(int i = initialI; i < initialI + 10; i++) {
            for(int j = initialJ; j < initialJ + 10; j++) {
                map[i][j] = true;
            }
        }
    }

}
