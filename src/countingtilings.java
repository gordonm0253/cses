import java.io.InputStream;
import java.util.*;

public class countingtilings {
    public static void main(String[] args) throws Exception {
        //Scanner sc = new Scanner(System.in);
        FastIO sc = new FastIO(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int pow = (int) (Math.pow(2, n));
        int mod = 1000000007;
        int[][] dp = new int[m + 1][pow];
        boolean[] ok = new boolean[pow]; // mask, include
        int full = pow - 1;
        for (int mask = 0; mask < pow; mask++) {
            ok[mask] = works(mask, n);
        }
        dp[0][0] = 1;
        for (int i = 0; i < m; i++) {
            for (int mask = 0; mask < pow; mask++) {
                int comp = (~mask) & full;
                for (int next = comp; ; next = (next - 1) & comp) {
                    if (ok[comp & ~next]) {
                        dp[i + 1][next] += dp[i][mask];
                        dp[i + 1][next] %= mod;
                    }
                    if (next == 0) break;
                }
            }
        }
        System.out.println(dp[m][0]);
    }

    public static boolean works(int newNum, int n) {
        int streak = 0;
        for (int i = 0; i < n; i++) {
            if ((newNum >> i & 1) == 1) {
                streak++;
            } else {
                if (streak % 2 == 1) return false;
                streak = 0;
            }
        }
        return streak % 2 == 0;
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
