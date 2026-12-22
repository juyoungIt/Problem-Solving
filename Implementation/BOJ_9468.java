// BOJ - 9468
// Problem Sheet - https://acmicpc.net/problem/9468

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int p = Integer.parseInt(br.readLine());
        StringTokenizer st;
        while (p-- > 0) {
            st = new StringTokenizer(br.readLine());
            int count = 0;
            int prev = 0;
            int setNum = Integer.parseInt(st.nextToken());
            sb.append(setNum).append(" ");
            for (int i=0; i<15; i++) {
                int cur = Integer.parseInt(st.nextToken());
                if (i == 0) {
                    prev = cur;
                    continue;
                }
                if (prev < cur) {
                    count++;
                }
                prev = cur;
            }
            sb.append(count).append("\n");
        }
        System.out.println(sb);
        br.close();
    }
}
