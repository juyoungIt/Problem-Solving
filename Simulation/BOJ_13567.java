// BOJ - 13567
// Problem Sheet - https://acmicpc.net/problem/13567

import java.util.*;
import java.io.*;

public class Main {

    private static final int[] xi = { 1, 0, -1, 0 };
    private static final int[] yi = { 0, -1, 0, 1 };

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int m = Integer.parseInt(st.nextToken());
        int n = Integer.parseInt(st.nextToken());
        int curX = 0, curY = 0;
        int curDirection = 0;
        while (n-- > 0) {
            st = new StringTokenizer(br.readLine());
            String command = st.nextToken();
            int code = Integer.parseInt(st.nextToken());
            switch (command) {
                case "MOVE":
                    curX += code * xi[curDirection];
                    curY += code * yi[curDirection];
                    if (!isValid(curX, curY, m)) {
                        System.out.println(-1);
                        return;
                    }
                    break;
                case "TURN":
                    curDirection = (code == 0) ? (curDirection + 3) % 4 : (curDirection + 1) % 4;
                    break;
            }
        }
        System.out.printf("%d %d\n", curX, curY);
        br.close();
    }

    private static boolean isValid(int x, int y, int m) {
        return 0<=x && x<=m && 0<=y && y<=m;
    }
}