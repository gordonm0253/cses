import java.io.InputStream;
import java.util.*;

public class increasingsubsequence2 {
    public static void main(String[] args) throws Exception {
        //Scanner sc = new Scanner(System.in);
        FastIO sc = new FastIO(System.in);
        int mod = 1000000007;
        int n = sc.nextInt();
        int[] x = new int[n + 1];
        HashSet<Integer> set = new HashSet<>();
        for (int i = 1; i <= n; i++) {
            x[i] = sc.nextInt();
            set.add(x[i]);
        }
        ArrayList<Integer> arr = new ArrayList<>(set);
        arr.sort(Comparator.comparingInt(a -> a));
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.size(); i++) {
            map.put(arr.get(i), i + 1);
        }
        long[] dp = new long[n + 1];
        dp[1] = 1;
        FenwickTree ft = new FenwickTree(arr.size());
        ft.update(map.get(x[1]), 1);
        for (int i = 2; i <= n; i++) {
            int idx = map.get(x[i]);
            dp[i] = ft.rsq(idx - 1);
            dp[i]++;
            dp[i] %= mod;
            ft.update(idx, dp[i]);
        }
        long ans = 0;
        for (int i = 1; i <= n; i++) {
            ans += dp[i];
            ans %= mod;
        }
        System.out.println(ans);
    }

    public static class FenwickTree {
        long[] array;

        public FenwickTree(int size) {
            array = new long[size + 1];
        }

        public long rsq(int ind) {
            long sum = 0;
            while (ind > 0) {
                sum += array[ind];
                ind -= ind & (-ind);
            }

            return sum;
        }

        public void update(int ind, long value) {
            while (ind < array.length) {
                array[ind] += value;
                ind += ind & (-ind);
            }
        }

        public int size() {
            return array.length - 1;
        }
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
