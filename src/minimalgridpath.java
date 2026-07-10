import java.io.*;
import java.util.*;

public class minimalgridpath {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int[][] grid = new int[n][n];
        for (int i = 0; i < n; i++) {
            String str = br.readLine();
            for (int j = 0; j < n; j++) {
                grid[i][j] = (str.charAt(j) - 'A');
            }
        }
        if (n == 1) {
            System.out.println((char) (grid[0][0] + 'A'));
        } else {
            StringBuilder sb = new StringBuilder();
            boolean[][] valid = new boolean[n][n];
            valid[0][1] = true;
            valid[1][0] = true;
            sb.append((char) (grid[0][0] + 'A'));
            int[] row = new int[n];
            int[] col = new int[n];
            row[0] = 1;
            row[1] = 0;
            col[0] = 0;
            col[1] = 1;
            int numValid = 2;

            for (int d = 0; d < 2 * n - 2; d++) {


                int min = 25;
                for (int i = 0; i < numValid; i++) {
                    min = Math.min(min, grid[row[i]][col[i]]);
                }
                int[] newR = new int[n];
                int[] newC = new int[n];
                int ptr = 0;
                for (int i = 0; i < numValid; i++) {
                    if (grid[row[i]][col[i]] == min) {
                        if (row[i] + 1 < n && !valid[row[i] + 1][col[i]]) {
                            newR[ptr] = row[i] + 1;
                            newC[ptr] = col[i];
                            valid[row[i] + 1][col[i]] = true;
                            ptr++;
                        }
                        if (col[i] + 1 < n && !valid[row[i]][col[i] + 1]) {
                            newR[ptr] = row[i];
                            newC[ptr] = col[i] + 1;
                            valid[row[i]][col[i] + 1] = true;
                            ptr++;
                        }
                    }
                }
                numValid = ptr;
                row = newR;
                col = newC;
                sb.append((char) (min + 'A'));
                //System.out.println();
            }

            //sb.append((char) (grid[n - 1][n - 1] + 'A'));
            System.out.println(sb);
        }
        br.close();
    }

    public static ArrayList<ArrayList<Integer>> buildGraph(int n, int m, FastIO sc, boolean directed) throws Exception {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            graph.get(u).add(v);
            if (!directed) {
                graph.get(v).add(u);
            }
        }
        return graph;
    }

    public static ArrayList<ArrayList<Integer>> buildDirectedGraph(int n, int m, FastIO sc) throws Exception {
        return buildGraph(n, m, sc, true);
    }

    public static ArrayList<ArrayList<Integer>> buildUndirectedGraph(int n, int m, FastIO sc) throws Exception {
        return buildGraph(n, m, sc, false);
    }

    static final Random random = new Random();

    static void ruffleSort(int[] a) {
        int n = a.length;
        for (int i = 0; i < n; i++) {
            int oi = random.nextInt(n), temp = a[oi];
            a[oi] = a[i];
            a[i] = temp;
        }
        Arrays.sort(a);
    }

    public static class FastIO {
        InputStream dis;
        byte[] buffer = new byte[1 << 17];
        int pointer = 0;

        public FastIO(InputStream is) {
            dis = is;
        }

        int nextInt() throws Exception {
            int ret = 0;
            byte b;
            do {
                b = nextByte();
            } while (b <= ' ');
            boolean negative = false;
            if (b == '-') {
                negative = true;
                b = nextByte();
            }
            while (b >= '0' && b <= '9') {
                ret = 10 * ret + b - '0';
                b = nextByte();
            }
            return (negative) ? -ret : ret;
        }

        byte nextByte() throws Exception {
            if (pointer == buffer.length) {
                dis.read(buffer, 0, buffer.length);
                pointer = 0;
            }
            return buffer[pointer++];
        }

        public void close() throws Exception {
            if (dis == null) {
                return;
            }
            dis.close();
        }
    }
}
