// BOJ - 2846
// Problem Sheet - https://acmicpc.net/problem/2846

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
        int maxDiff = 0;
        int prev = arr[0];
        for (int i=1; i<n; i++) {
            if (arr[i - 1] >= arr[i]) {
                maxDiff = Math.max(maxDiff, arr[i - 1] - prev);
                prev = arr[i];
            }
        }
        maxDiff = Math.max(maxDiff, arr[n - 1] - prev);
        System.out.println(maxDiff);
    }
}
