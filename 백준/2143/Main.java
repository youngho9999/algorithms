import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {


        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long target = Long.parseLong(br.readLine());

        int n = Integer.parseInt(br.readLine());
        long[] arr1 = new long[n];
        StringTokenizer st = new StringTokenizer(br.readLine());

        for(int i = 0; i < n ; i ++) {
            arr1[i] = Long.parseLong(st.nextToken());
        }

        int m = Integer.parseInt(br.readLine());
        long[] arr2 = new long[m];
        st = new StringTokenizer(br.readLine());

        for(int i = 0; i < m; i++) {
            arr2[i] = Long.parseLong(st.nextToken());
        }

        Map<Long, Integer> sumCount1 = sumCounts(arr1);
        Map<Long, Integer> sumCount2 = sumCounts(arr2);

        long ans = 0;

        for(long x : sumCount1.keySet()) {

            long b = target - x;

            if(sumCount2.containsKey(b)) {
                ans += (long) sumCount1.get(x) * sumCount2.get(b);
            }

        }

        System.out.println(ans);
    }

    private static Map<Long, Integer> sumCounts(long[] arr) {
        int n = arr.length;

        long[] sums = new long[n];
        sums[0] = arr[0];

        for(int i = 1; i < n; i++) {
            sums[i] = sums[i-1] + arr[i];
        }

        Map<Long,Integer> sumCount = new HashMap<>();

        for(int s2 = 0; s2 < n; s2++) {
            for(int s1 = 0; s1 <= s2; s1++) {
                long tempSum = getRangeSum(s1,s2,sums);
                sumCount.put(tempSum,sumCount.getOrDefault(tempSum, 0) + 1);
            }
        }

        return sumCount;
    }

    private static long getRangeSum(int s1, int s2, long[] sums) {
        if(s1 == 0) {
            return sums[s2];
        }

        return sums[s2] - sums[s1-1];
    }



}
