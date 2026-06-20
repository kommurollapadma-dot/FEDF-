import java.util.*;

public class SmartPetCareSystem {

    // ================= PET =================
    static class Pet {
        int id;
        String name;
        int priority;

        Pet(int id, String name, int priority) {
            this.id = id;
            this.name = name;
            this.priority = priority;
        }

        public String toString() {
            return "Pet ID: " + id +
                    " Name: " + name +
                    " Priority: " + priority;
        }
    }

    // ================= AVL TREE =================
    static class AVLNode {
        Pet pet;
        AVLNode left, right;
        int height;

        AVLNode(Pet pet) {
            this.pet = pet;
            height = 1;
        }
    }

    static class AVLTree {

        int height(AVLNode node) {
            return node == null ? 0 : node.height;
        }

        int getBalance(AVLNode node) {
            return node == null ? 0 :
                    height(node.left) - height(node.right);
        }

        AVLNode rightRotate(AVLNode y) {

            AVLNode x = y.left;
            AVLNode t2 = x.right;

            x.right = y;
            y.left = t2;

            y.height =
                    Math.max(height(y.left),
                            height(y.right)) + 1;

            x.height =
                    Math.max(height(x.left),
                            height(x.right)) + 1;

            return x;
        }

        AVLNode leftRotate(AVLNode x) {

            AVLNode y = x.right;
            AVLNode t2 = y.left;

            y.left = x;
            x.right = t2;

            x.height =
                    Math.max(height(x.left),
                            height(x.right)) + 1;

            y.height =
                    Math.max(height(y.left),
                            height(y.right)) + 1;

            return y;
        }

        AVLNode insert(AVLNode node, Pet pet) {

            if (node == null)
                return new AVLNode(pet);

            if (pet.id < node.pet.id)
                node.left = insert(node.left, pet);

            else if (pet.id > node.pet.id)
                node.right = insert(node.right, pet);

            else
                return node;

            node.height = 1 +
                    Math.max(height(node.left),
                            height(node.right));

            int balance = getBalance(node);

            if (balance > 1 &&
                    pet.id < node.left.pet.id)
                return rightRotate(node);

            if (balance < -1 &&
                    pet.id > node.right.pet.id)
                return leftRotate(node);

            if (balance > 1 &&
                    pet.id > node.left.pet.id) {

                node.left = leftRotate(node.left);

                return rightRotate(node);
            }

            if (balance < -1 &&
                    pet.id < node.right.pet.id) {

                node.right = rightRotate(node.right);

                return leftRotate(node);
            }

            return node;
        }

        void inorder(AVLNode root) {

            if (root != null) {

                inorder(root.left);

                System.out.println(root.pet);

                inorder(root.right);
            }
        }
    }

    // ================= B TREE =================
    static class BTree {

        TreeSet<Integer> set = new TreeSet<>();

        void insert(int key) {
            set.add(key);
        }

        void display() {
            System.out.println(set);
        }
    }

    // ================= B+ TREE =================
    static class BPlusTree {

        TreeMap<Integer, String> map =
                new TreeMap<>();

        void insert(int key, String value) {
            map.put(key, value);
        }

        void display() {

            for (Map.Entry<Integer, String> e :
                    map.entrySet()) {

                System.out.println(
                        e.getKey() + " -> " +
                                e.getValue());
            }
        }
    }

    // ================= FENWICK TREE =================
    static class FenwickTree {

        int[] bit;
        int n;

        FenwickTree(int n) {

            this.n = n;

            bit = new int[n + 1];
        }

        void update(int index, int value) {

            while (index <= n) {

                bit[index] += value;

                index += index & (-index);
            }
        }

        int query(int index) {

            int sum = 0;

            while (index > 0) {

                sum += bit[index];

                index -= index & (-index);
            }

            return sum;
        }
    }

    // ================= SEGMENT TREE =================
    static class SegmentTree {

        int[] tree;
        int n;

        SegmentTree(int[] arr) {

            n = arr.length;

            tree = new int[4 * n];

            build(arr, 0, 0, n - 1);
        }

        void build(int[] arr,
                   int node,
                   int start,
                   int end) {

            if (start == end) {

                tree[node] = arr[start];
            }

            else {

                int mid = (start + end) / 2;

                build(arr,
                        2 * node + 1,
                        start,
                        mid);

                build(arr,
                        2 * node + 2,
                        mid + 1,
                        end);

                tree[node] =
                        tree[2 * node + 1]
                                +
                                tree[2 * node + 2];
            }
        }

        int query(int node,
                  int start,
                  int end,
                  int l,
                  int r) {

            if (r < start || end < l)
                return 0;

            if (l <= start && end <= r)
                return tree[node];

            int mid = (start + end) / 2;

            return query(
                    2 * node + 1,
                    start,
                    mid,
                    l,
                    r)
                    +
                    query(
                            2 * node + 2,
                            mid + 1,
                            end,
                            l,
                            r);
        }
    }

    // ================= GRAPH =================
    static class Edge {

        int src, dest, weight;

        Edge(int s, int d, int w) {

            src = s;
            dest = d;
            weight = w;
        }
    }

    static class Graph {

        int V;

        List<List<Edge>> adj;

        Graph(int V) {

            this.V = V;

            adj = new ArrayList<>();

            for (int i = 0; i < V; i++)
                adj.add(new ArrayList<>());
        }

        void addEdge(int u,
                     int v,
                     int w) {

            adj.get(u).add(
                    new Edge(u, v, w));

            adj.get(v).add(
                    new Edge(v, u, w));
        }

        // BFS
        void bfs(int start) {

            boolean[] visited =
                    new boolean[V];

            Queue<Integer> q =
                    new LinkedList<>();

            visited[start] = true;

            q.add(start);

            while (!q.isEmpty()) {

                int node = q.poll();

                System.out.print(node + " ");

                for (Edge e : adj.get(node)) {

                    if (!visited[e.dest]) {

                        visited[e.dest] = true;

                        q.add(e.dest);
                    }
                }
            }

            System.out.println();
        }

        // DFS
        void dfs(int start) {

            boolean[] visited =
                    new boolean[V];

            dfsUtil(start, visited);

            System.out.println();
        }

        void dfsUtil(int node,
                     boolean[] visited) {

            visited[node] = true;

            System.out.print(node + " ");

            for (Edge e : adj.get(node)) {

                if (!visited[e.dest])
                    dfsUtil(e.dest,
                            visited);
            }
        }

        // DIJKSTRA
        void dijkstra(int src) {

            int[] dist =
                    new int[V];

            Arrays.fill(dist,
                    Integer.MAX_VALUE);

            dist[src] = 0;

            PriorityQueue<int[]> pq =
                    new PriorityQueue<>(
                            Comparator.comparingInt(
                                    a -> a[1]));

            pq.add(new int[]{src, 0});

            while (!pq.isEmpty()) {

                int[] curr = pq.poll();

                int u = curr[0];

                for (Edge e : adj.get(u)) {

                    if (dist[u] + e.weight
                            < dist[e.dest]) {

                        dist[e.dest] =
                                dist[u] + e.weight;

                        pq.add(new int[]{
                                e.dest,
                                dist[e.dest]
                        });
                    }
                }
            }

            for (int i = 0; i < V; i++) {

                System.out.println(
                        src + " -> " +
                                i + " = " +
                                dist[i]);
            }
        }

        // PRIMS
        void prims() {

            boolean[] mst =
                    new boolean[V];

            PriorityQueue<Edge> pq =
                    new PriorityQueue<>(
                            Comparator.comparingInt(
                                    e -> e.weight));

            mst[0] = true;

            pq.addAll(adj.get(0));

            int total = 0;

            while (!pq.isEmpty()) {

                Edge e = pq.poll();

                if (mst[e.dest])
                    continue;

                mst[e.dest] = true;

                total += e.weight;

                for (Edge next :
                        adj.get(e.dest)) {

                    if (!mst[next.dest])
                        pq.add(next);
                }
            }

            System.out.println(total);
        }
    }

    // ================= KRUSKAL =================
    static class Kruskal {

        int[] parent;

        Kruskal(int n) {

            parent = new int[n];

            for (int i = 0; i < n; i++)
                parent[i] = i;
        }

        int find(int x) {

            if (parent[x] == x)
                return x;

            return parent[x] =
                    find(parent[x]);
        }

        void union(int a, int b) {

            int pa = find(a);
            int pb = find(b);

            parent[pa] = pb;
        }

        void kruskal(List<Edge> edges,
                     int V) {

            edges.sort(
                    Comparator.comparingInt(
                            e -> e.weight));

            int total = 0;

            for (Edge e : edges) {

                if (find(e.src)
                        !=
                        find(e.dest)) {

                    union(e.src,
                            e.dest);

                    total += e.weight;
                }
            }

            System.out.println(total);
        }
    }

    // ================= RADIX SORT =================
    static void radixSort(int[] arr) {

        int max =
                Arrays.stream(arr)
                        .max()
                        .getAsInt();

        for (int exp = 1;
             max / exp > 0;
             exp *= 10)

            countingSort(arr, exp);
    }

    static void countingSort(int[] arr,
                             int exp) {

        int n = arr.length;

        int[] output = new int[n];

        int[] count = new int[10];

        for (int j : arr)
            count[(j / exp) % 10]++;

        for (int i = 1; i < 10; i++)
            count[i] += count[i - 1];

        for (int i = n - 1; i >= 0; i--) {

            output[
                    count[
                            (arr[i] / exp) % 10
                            ] - 1
                    ] = arr[i];

            count[
                    (arr[i] / exp) % 10
                    ]--;
        }

        System.arraycopy(output,
                0,
                arr,
                0,
                n);
    }

    // ================= GREEDY =================
    static void greedy() {

        int[] profits =
                {100, 80, 50, 30};

        Arrays.sort(profits);

        int total = 0;

        for (int i = profits.length - 1;
             i >= 0;
             i--)

            total += profits[i];

        System.out.println(total);
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        // AVL
        AVLTree avl = new AVLTree();

        AVLNode root = null;

        root = avl.insert(root,
                new Pet(10,
                        "Dog",
                        2));

        root = avl.insert(root,
                new Pet(20,
                        "Cat",
                        1));

        root = avl.insert(root,
                new Pet(5,
                        "Rabbit",
                        3));

        avl.inorder(root);

        // B TREE
        BTree bt = new BTree();

        bt.insert(101);
        bt.insert(205);
        bt.insert(150);

        bt.display();

        // B+ TREE
        BPlusTree bp =
                new BPlusTree();

        bp.insert(1,
                "Dog Record");

        bp.insert(2,
                "Cat Record");

        bp.display();

        // FENWICK TREE
        FenwickTree ft =
                new FenwickTree(5);

        ft.update(1, 5);
        ft.update(2, 3);
        ft.update(3, 7);

        System.out.println(
                ft.query(3));

        // SEGMENT TREE
        int[] arr =
                {1, 2, 3, 4, 5};

        SegmentTree st =
                new SegmentTree(arr);

        System.out.println(
                st.query(
                        0,
                        0,
                        arr.length - 1,
                        1,
                        3));

        // GRAPH
        Graph g = new Graph(5);

        List<Edge> edges =
                new ArrayList<>();

        g.addEdge(0, 1, 2);
        edges.add(
                new Edge(0,1,2));

        g.addEdge(0, 2, 4);
        edges.add(
                new Edge(0,2,4));

        g.addEdge(1, 3, 7);
        edges.add(
                new Edge(1,3,7));

        g.addEdge(2, 4, 1);
        edges.add(
                new Edge(2,4,1));

        g.bfs(0);

        g.dfs(0);

        g.dijkstra(0);

        g.prims();

        Kruskal k =
                new Kruskal(5);

        k.kruskal(edges, 5);

        // RADIX SORT
        int[] nums =
                {170,45,75,90,802,24,2,66};

        radixSort(nums);

        for (int x : nums)
            System.out.print(x + " ");

        System.out.println();

        // GREEDY
        greedy();
    }
}