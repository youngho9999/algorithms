import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {


        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long target = Long.parseLong(br.readLine());

        long[] powerOfThree = new long[20];
        powerOfThree[0] = 1;
        for(int i = 1; i < powerOfThree.length; i++) {
            powerOfThree[i] = 3*powerOfThree[i-1];
        }

        Set<Long> sumOfThreePower = new HashSet<>();
        recursiveSearch(sumOfThreePower, 0, powerOfThree, 0);
        sumOfThreePower.remove(0L);

        if(sumOfThreePower.contains(target)) {
            System.out.println("YES");
            return;
        }

        System.out.println("NO");
    }

    static void recursiveSearch(Set<Long> sums, int nowIndex,  long[] powerOfThree, long sum) {
        if(nowIndex == powerOfThree.length) {
            return;
        }

        sums.add(sum + powerOfThree[nowIndex]);
        sums.add(sum);

        recursiveSearch(sums, nowIndex+1, powerOfThree, sum + powerOfThree[nowIndex]);
        recursiveSearch(sums, nowIndex+1, powerOfThree, sum);
    }


}
