// BOJ - 14492
// Problem Sheet - https://acmicpc.net/problem/14492

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[][] ma = new int[n][n];
        int[][] mb = new int[n][n];
        StringTokenizer st;
        for (int i=0; i<n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j=0; j<n; j++) {
                ma[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        for (int i=0; i<n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j=0; j<n; j++) {
                mb[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        br.close();
        int count = 0;
        for (int i=0; i<n; i++) {
            for (int j=0; j<n; j++) {
                boolean c = false;
                for (int k=0; k<n; k++) {
                    if (ma[i][k] == 1 && mb[k][j] == 1) {
                        c = true;
                        break;
                    }
                }
                if (c) count++;
            }
        }
        System.out.println(count);
    }
}
