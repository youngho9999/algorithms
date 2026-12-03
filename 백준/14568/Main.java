import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        if(n < 6) {
            System.out.println(0);
            return;
        }

        int count = 0;

        for(int j = 2; j < n; j+=2) {
            int remain = n - j;
            count += (remain - 2) / 2;
        }

        System.out.println(count);
    }

}
