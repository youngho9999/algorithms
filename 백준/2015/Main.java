import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        long k = Long.parseLong(st.nextToken());

        st = new StringTokenizer(br.readLine());

        long[] arr = new long[n];
        for (int i = 0; i < n; i++) {
            arr[i] = Long.parseLong(st.nextToken());
        }

        Map<Long, Long> sumCount = new HashMap<>();
        long tempSum = arr[0];
        sumCount.put(0L, 1L);
        sumCount.put(tempSum, sumCount.getOrDefault(tempSum, 0L) + 1L);

        long ans = 0;
        if (arr[0] == k) {
            ans++;
        }
        
        for (int i = 1; i < n; i++) {
            tempSum += arr[i];

            long tempTarget = tempSum - k;
            ans += sumCount.getOrDefault(tempTarget, 0L);

            
            sumCount.put(tempSum, sumCount.getOrDefault(tempSum, 0L) + 1);
        }
        
        System.out.println(ans);
    }
}
