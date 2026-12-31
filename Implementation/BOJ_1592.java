// BOJ - 1592
// Problem Sheet - https://acmicpc.net/problem/1592

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        br.close();
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int l = Integer.parseInt(st.nextToken());
        int[] count = new int[n];
        int throwCount = 0;
        int ballLocation = 0;
        count[ballLocation]++;
        while (true) {
            if (count[ballLocation] == m) break;
            int nextLocation = (count[ballLocation] % 2 != 0)
                ? (ballLocation + l) % n 
                : (ballLocation - l + n) % n;
            count[nextLocation]++;
            ballLocation = nextLocation;
            throwCount++;
        }
        System.out.println(throwCount);
    }
}
