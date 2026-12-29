// BOJ - 2947
// Problem Sheet - https://acmicpc.net/problem/2947

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int[] arr = new int[5];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i=0; i<5; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        br.close();
        while (!isAligned(arr)) {
            for (int i=0; i<arr.length-1; i++) {
                if (arr[i] > arr[i + 1]) {
                    swap(arr, i, i + 1);
                    capture(sb, arr);
                }
            }
        }
        System.out.println(sb);
    }

    private static void swap(int[] arr, int a, int b) {
        int tmp = arr[a];
        arr[a] = arr[b];
        arr[b] = tmp;
    }

    private static boolean isAligned(int[] arr) {
        for (int i=1; i<arr.length; i++) {
            if (arr[i] != arr[i - 1] + 1) {
                return false;
            }
        }
        return true;
    }

    private static void capture(StringBuilder sb, int[] arr) {
        for (int e : arr) {
            sb.append(e).append(" ");
        }
        sb.append("\n");
    }
}
