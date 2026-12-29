import java.io.InputStream;
import java.util.*;

public class moviefestival2 {
    public static void main(String[] args) throws Exception {
        //Scanner sc = new Scanner(System.in);
        FastIO sc = new FastIO(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[][] movies = new int[n][2];
        for (int i = 0; i < n; i++) {
            movies[i][0] = sc.nextInt();
            movies[i][1] = sc.nextInt();
        }
        Arrays.sort(movies, (o1, o2) -> {
            if (o1[1] == o2[1]) {
                return o1[0] - o2[0];
            }
            return o1[1] - o2[1];
        });
        TreeMap<Integer, Integer> map = new TreeMap<>();
        int total = 0;
        int ct = 0;
        for (int i = 0; i < n; i++) {
            int start = movies[i][0];
            int end = movies[i][1];
            //System.out.println(start + " " + end);
            if (map.isEmpty()) {
                map.put(end, 1);
                ct++;
                total++;
            } else {
                Integer lastEnd = map.lowerKey(start + 1);
                //System.out.println(lastEnd);
                if (lastEnd == null) {
                    if (total < k) {
                        map.put(end, map.getOrDefault(end, 0) + 1);
                        ct++;
                        total++;
                    }
                } else {
                    map.put(lastEnd, map.get(lastEnd) - 1);
                    if (map.get(lastEnd) == 0) {
                        map.remove(lastEnd);
                        total--;
                    }
                    map.put(end, map.getOrDefault(end, 0) + 1);
                    ct++;
                    total++;
                }
            }
        }
        System.out.println(ct);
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
