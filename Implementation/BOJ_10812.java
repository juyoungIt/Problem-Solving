// BOJ - 10812
// Problem Sheet - https://acmicpc.net/problem/10812

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int[] buckets = new int[n];
        for (int i=0; i<n; i++) {
            buckets[i] = i + 1;
        }
        for (int t=0; t<m; t++) {
            st = new StringTokenizer(br.readLine());
            int i = Integer.parseInt(st.nextToken());
            int j = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());
            rotate(buckets, i, j, k);
        }
        br.close();
        StringBuilder sb = new StringBuilder();
        for (int bucket : buckets) {
            sb.append(bucket).append(" ");
        }
        System.out.println(sb);
    }

    private static void rotate(int[] arr, int i, int j, int k) {
        int len = arr.length;
        int[] newArr = new int[len];
        System.arraycopy(arr, 0, newArr, 0, len);
        System.arraycopy(arr, k - 1, newArr, i - 1, j - k + 1);
        System.arraycopy(arr, i - 1, newArr, i + j - k, k - i);
        System.arraycopy(newArr, 0, arr, 0, len);
    }
}
