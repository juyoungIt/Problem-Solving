// BOJ - 31416
// Problem Sheet - https://acmicpc.net/problem/31416

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int q = Integer.parseInt(br.readLine());
        StringTokenizer st;
        while (q-- > 0) {
            st = new StringTokenizer(br.readLine());
            int ta = Integer.parseInt(st.nextToken());
            int tb = Integer.parseInt(st.nextToken());
            int va = Integer.parseInt(st.nextToken());
            int vb = Integer.parseInt(st.nextToken());
            int answer = Integer.MAX_VALUE;
            for (int k=0; k<=va; k++) {
                int d = tb * vb + ta * k;
                int s = ta * (va - k);
                answer = Math.min(answer, Math.max(d, s));
            }
            sb.append(answer).append("\n");
        }
        br.close();
        System.out.println(sb);
    }
}