// BOJ - 1384
// Problem Sheet - https://acmicpc.net/problem/1384

import java.util.*;
import java.io.*;

public class Main {

    private static final String TEMPLATE_A = "%s was nasty about %s";
    private static final String TEMPLATE_B = "Nobody was nasty";
    private static final String HEADER = "Group %d";

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;
        int groupNumber = 1;
        while (true) {
            int n = Integer.parseInt(br.readLine());
            if (n == 0) break;
            String[] kids = new String[n];
            char[][] msg = new char[n][n - 1];
            for (int i=0; i<n; i++) {
                st = new StringTokenizer(br.readLine());
                kids[i] = st.nextToken();
                for (int j=0; j<n-1; j++) {
                    msg[i][j] = st.nextToken().charAt(0);
                }
            }
            sb.append(String.format(HEADER, groupNumber++)).append("\n");
            boolean isNegative = false;
            for (int i=0; i<n; i++) {
                for (int j=0; j<n-1; j++) {
                    if (msg[i][j] == 'N') {
                        isNegative = true;
                        sb.append(String.format(TEMPLATE_A, kids[(i - j - 1 + n) % n], kids[i])).append("\n");
                    }
                }
            }
            if (!isNegative) sb.append(TEMPLATE_B).append("\n");
            sb.append("\n");
        }
        System.out.println(sb);
        br.close();
    }
}