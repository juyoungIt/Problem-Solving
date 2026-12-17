// BOJ - 15157
// Problem Sheet - https://acmicpc.net/problem/15157

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();
        int min = 100_001;
        for (int i=0; i<n; i++) {
            int nc = Integer.parseInt(st.nextToken());
            min = Math.min(min + 1, nc);
            sb.append(min).append(" ");
        }
        System.out.println(sb);
        br.close();
    }
}
