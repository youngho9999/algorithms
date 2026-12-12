import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {


        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        if(n == 1){
            System.out.println(0);
            return;
        }

        int myCounts = Integer.parseInt(br.readLine());

        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());

        for(int i = 0; i < n-1; i++) {
            pq.offer(Integer.parseInt(br.readLine()));
        }

        int lobbyCounts = 0;

        while(myCounts <= pq.peek()) {
            lobbyCounts++;
            int x = pq.poll();
            myCounts++;
            pq.offer(x-1);
        }

        System.out.println(lobbyCounts);
    }



}
