// BOJ - 32813
// Problem Sheet - https://acmicpc.net/problem/32813

import java.util.*;
import java.io.*;

public class Main {

    private static final int[] xi = { 0, 1, 1, 1, 0, -1, -1, -1 };
    private static final int[] yi = { -1, -1, 0, 1, 1, -1, 0, 1 };

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());
        boolean[][] map = new boolean[r][c];
        for (int i=0; i<r; i++) {
            String row = br.readLine();
            for (int j=0; j<row.length(); j++) {
                map[i][j] = row.charAt(j) == '0';
            }
        }
        br.close();
        int count = 0;
        int tr = 0, tc = 0;
        for (int i=0; i<r; i++) {
            for (int j=0; j<c; j++) {
                if (!map[i][j]) continue;
                boolean isCandidate = true;
                for (int k=0; k<8; k++) {
                    int nc = j + xi[k];
                    int nr = i + yi[k];
                    if (!isValid(nc, nr, c, r) || map[nr][nc]) {
                        isCandidate = false;
                        break;
                    }
                }
                if (isCandidate) {
                    tr = i;
                    tc = j;
                    count++;
                }
            }
        }
        if (count == 0) System.out.println("Oh no!");
        else if (count == 1) System.out.printf("%d %d\n", tr + 1, tc + 1);
        else System.out.printf("Oh no! %d locations\n", count);
    }

    private static boolean isValid(int x, int y, int c, int r) {
        return 0 <= x && x < c && 0 <= y && y < r;
    }
}
