// BOJ - 17127
// Problem Sheet - https://acmicpc.net/problem/17127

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
        int max = 0;
        for (int i=1; i<n; i++) {
            for (int j=i+1; j<n; j++) {
                for (int k=j+1; k<n; k++) {
                    int sum = prod(arr, 0, i) + prod(arr, i, j) + prod(arr, j, k) + prod(arr, k, n);
                    max = Math.max(max, sum);
                }
            }
        }
        System.out.println(max);
        br.close();
    }

    private static int prod(int[] a, int from, int to) {
        int result = 1;
        for (int i=from; i<to; i++) {
            result *= a[i];
        }
        return result;
    }
}
