import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        int maxGroup = Math.min(n/2, m);


        int nLeft = n - 2*maxGroup;
        int mLeft = m - maxGroup;

        k = k - nLeft - mLeft;

        if(k <= 0) {
            System.out.println(maxGroup);
            return;
        }

        int requiredGroup = (k-1) / 3 + 1;


        System.out.println(Math.max(0,maxGroup - requiredGroup));
    }

}
