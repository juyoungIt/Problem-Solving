// BOJ - 30873
// Problem Sheet - https://acmicpc.net/problem/30873

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st;
        int x = 0;
        while (n-- > 0) {
            st = new StringTokenizer(br.readLine());
            int pi = Integer.parseInt(st.nextToken());
            int ci = Integer.parseInt(st.nextToken());
            if (Math.abs(pi - x) <= ci) {
                x++;
            }
        }
        System.out.println(x);
        br.close();
    }
}
