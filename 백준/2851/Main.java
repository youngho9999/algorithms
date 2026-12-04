import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int[] scores = new int[10];

        for(int i = 0; i < 10; i++) {
            scores[i] = Integer.parseInt(br.readLine());
        }

        int sum = scores[0];

        for(int i = 1; i < 10; i++) {
            int currentAbsDifferent = Math.abs(100 - sum);
            int afterAbsDifferent = Math.abs(100 - sum - scores[i]);

            if(afterAbsDifferent <= currentAbsDifferent) {
                sum += scores[i];
            } else {
                break;
            }

        }

        System.out.println(sum);

    }

}
