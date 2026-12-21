// BOJ - 11675
// Problem Sheet - https://acmicpc.net/problem/11675

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        int[] map = new int[256];
        for (int i=0; i<256; i++) {
            map[(i ^ (i << 1)) & 0xFF] = i;
        }
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        br.close();
        for (int i=0; i<n; i++) {
            sb.append(map[Integer.parseInt(st.nextToken())]).append(" ");
        }
        System.out.println(sb);
    }
}