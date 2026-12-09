// BOJ - 2766
// Problem Sheet - https://acmicpc.net/problem/2766

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        while (true) {
            int n = Integer.parseInt(br.readLine());
            if (n == 0) break;
            int[] c = new int[n];
            for (int i=0; i<n; i++) {
                c[i] = Integer.parseInt(br.readLine());
            }
            int call = 0;
            int[] t = new int[n];
            while (!isFair(c)) {
                System.arraycopy(c, 0, t, 0, n);
                call++;
                for (int i=0; i<n; i++) {
                    c[(i + 1) % n] += t[i] / 2;
                    c[i] -= t[i] / 2;
                }
                for (int i=0; i<n; i++) {
                    c[i] += (c[i] % 2 == 1) ? 1 : 0;
                }
            }
            sb.append(call).append(" ").append(c[0]).append("\n");
        }
        System.out.println(sb);
        br.close();
    }

    private static boolean isFair(int[] c) {
        for (int i=1; i<c.length; i++) {
            if (c[i - 1] != c[i]) {
                return false;
            }
        }
        return true;
    }
}