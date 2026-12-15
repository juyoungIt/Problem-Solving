// BOJ - 35410
// Problem Sheet - https://acmicpc.net/problem/35410

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[] arr = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i=0; i<n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        br.close();
        Arrays.sort(arr);
        int cur = 0;
        for (int i=0; i<n; i++) {
            cur = Math.max(cur, arr[i]) + 1;
        }
        System.out.println(cur);
    }
}
