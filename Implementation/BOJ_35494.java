// BOJ - 35494
// Problem Sheet - https://acmicpc.net/problem/35494

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int cur = 0, v = 0;
        for (int i=0; i<n; i++) {
            int r = Integer.parseInt(st.nextToken());
            if (r > cur) cur = r;
            v = (v + cur) % 3;
        }
        System.out.println(v % 3 == 0 ? "Delicious!" : "Oh My God!");
        br.close();
    }
}