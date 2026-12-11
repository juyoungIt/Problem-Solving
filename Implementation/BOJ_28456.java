// BOJ - 28456
// Problem Sheet - https://acmicpc.net/problem/28456

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[][] arr = new int[n][n];
        StringTokenizer st;
        for (int i=0; i<n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j=0; j<n; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        int q = Integer.parseInt(br.readLine());
        while (q-- > 0) {
            st = new StringTokenizer(br.readLine());
            int code = Integer.parseInt(st.nextToken());
            switch (code) {
                case 1:
                    int i = Integer.parseInt(st.nextToken()) - 1;
                    int lastElement = arr[i][n - 1];
                    System.arraycopy(arr[i], 0, arr[i], 1, n - 1);
                    arr[i][0] = lastElement;
                    break;
                case 2:
                    int[][] a = new int[n][n];
                    for (int r=0; r<n; r++) {
                        for (int c=0; c<n; c++) {
                            a[c][n - 1 - r] = arr[r][c];
                        }
                    }
                    arr = a;
                    break;
            }
        }
        br.close();
        StringBuilder sb = new StringBuilder();
        for (int i=0; i<n; i++) {
            for (int j=0; j<n; j++) {
                sb.append(arr[i][j]).append(" ");
            }
            sb.append("\n");
        }
        System.out.println(sb);
    }
}