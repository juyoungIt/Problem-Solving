// BOJ - 8582
// Problem Sheet - https://acmicpc.net/problem/8582

import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int n = Integer.parseInt(br.readLine());
        int[] w = new int[n];
        for (int i=0; i<n; i++) {
            w[i] = Integer.parseInt(br.readLine());
        }
        br.close();
        int[] east = new int[n];
        int max = 0;
        for (int i=n-1; i>=0; i--) {
            max = Math.max(max, w[i]);
            east[i] = max;
        }
        max = 0;
        for (int i=0; i<n; i++) {
            max = Math.max(max, w[i]);
            sb.append(max).append(" ").append(east[i]).append("\n");
        }
        System.out.println(sb);
    }
}