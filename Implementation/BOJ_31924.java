// BOJ - 31924
// Problem Sheet - https://acmicpc.net/problem/31924

import java.util.*;
import java.io.*;

public class Main {

    private static final int[] xi = { 0, 1, 1, 1, 0, -1, -1, -1 };
    private static final int[] yi = { -1, -1, 0, 1, 1, 1, 0, -1 };

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        char[][] board = new char[n][n];
        for (int i=0; i<n; i++) {
            String row = br.readLine();
            for (int j=0; j<n; j++) {
                board[i][j] = row.charAt(j);
            }
        }
        int answer = 0;
        StringBuilder tmp;
        for (int i=0; i<n; i++) {
            for (int j=0; j<n; j++) {
                if (board[i][j] != 'M') continue;
                for (int k=0; k<8; k++) {
                    tmp = new StringBuilder();
                    int curX = j, curY = i;
                    for (int l=0; l<5; l++) {
                        if (!isValid(curX, curY, n)) break;
                        tmp.append(board[curY][curX]);
                        curX = curX + xi[k];
                        curY = curY + yi[k];
                    }
                    if (tmp.toString().equals("MOBIS")) {
                        answer++;
                    }
                }
            }
        }
        System.out.println(answer);
        br.close();
    }

    private static boolean isValid(int x, int y, int n) {
        return 0<=x && x<n && 0<=y && y<n;
    }
}