// BOJ - 4689
// Problem Sheet - https://acmicpc.net/problem/4689

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;
        while (true) {
            String row = br.readLine();
            if (row == null) break;
            st = new StringTokenizer(row);
            String src = st.nextToken();
            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());
            String result = Integer.toString(Integer.parseInt(src, from), to).toUpperCase();
            sb.append(String.format("%7s\n", result.length() > 7 ? "ERROR" : result));
        }
        System.out.println(sb);
        br.close();
    }
}
