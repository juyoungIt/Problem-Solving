// BOJ - 26021
// Problem Sheet - https://acmicpc.net/problem/26021

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        String bridge = br.readLine();
        br.close();
        int pos = 0;
        while (pos < n && k > 0) {
            char next = (pos == 0) ? 'L' : (bridge.charAt(pos - 1) == 'L' ? 'R' : 'L');
            char step = bridge.charAt(pos);
            if (next != step) {
                k--;
            }
            pos++;
        }
        System.out.println(k);
    }
}
