import java.util.*;

/*
========================================================
JOBMATCH
Intelligent Job Recruitment & Talent Matching System
Covers:
M1 - Trees (BST)
M2 - Multiway Trees Concept + Range Query (Fenwick Tree)
M3 - Graph Algorithms (BFS, DFS)
M4 - Shortest Path (Dijkstra)
M5 - Sorting (Merge Sort)
M6 - Greedy + DP (Activity Selection + Knapsack + LIS)
========================================================
*/

class Candidate {
    int id;
    String name;
    int experience;
    String skill;

    Candidate(int id, String name, int experience, String skill) {
        this.id = id;
        this.name = name;
        this.experience = experience;
        this.skill = skill;
    }

    void display() {
        System.out.println(id + " | " + name + " | " + experience + " yrs | " + skill);
    }
}

/* ========================================================
   M1 - BST (Candidate Profile Management)
======================================================== */

class BSTNode {
    Candidate data;
    BSTNode left, right;

    BSTNode(Candidate data) {
        this.data = data;
    }
}

class CandidateBST {
    BSTNode root;

    BSTNode insert(BSTNode root, Candidate c) {
        if (root == null) return new BSTNode(c);

        if (c.id < root.data.id)
            root.left = insert(root.left, c);
        else
            root.right = insert(root.right, c);

        return root;
    }

    void insertCandidate(Candidate c) {
        root = insert(root, c);
    }

    void inorder(BSTNode root) {
        if (root != null) {
            inorder(root.left);
            root.data.display();
            inorder(root.right);
        }
    }

    void displayAll() {
        System.out.println("\nSorted Candidate Profiles (BST Inorder):");
        inorder(root);
    }
}

/* ========================================================
   M2 - Fenwick Tree (Hiring Statistics)
======================================================== */

class FenwickTree {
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

/* ========================================================
   M3 - Graph Algorithms (BFS + DFS)
======================================================== */

class Graph {
    int V;
    LinkedList<Integer>[] adj;

    Graph(int v) {
        V = v;
        adj = new LinkedList[v];
        for (int i = 0; i < v; i++)
            adj[i] = new LinkedList<>();
    }

    void addEdge(int v, int w) {
        adj[v].add(w);
    }

    void BFS(int s) {
        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();

        visited[s] = true;
        queue.add(s);

        System.out.print("BFS: ");

        while (!queue.isEmpty()) {
            s = queue.poll();
            System.out.print(s + " ");

            for (int n : adj[s]) {
                if (!visited[n]) {
                    visited[n] = true;
                    queue.add(n);
                }
            }
        }
        System.out.println();
    }

    void DFSUtil(int v, boolean[] visited) {
        visited[v] = true;
        System.out.print(v + " ");

        for (int n : adj[v]) {
            if (!visited[n])
                DFSUtil(n, visited);
        }
    }

    void DFS(int v) {
        boolean[] visited = new boolean[V];
        System.out.print("DFS: ");
        DFSUtil(v, visited);
        System.out.println();
    }
}

/* ========================================================
   M4 - Dijkstra Shortest Path
======================================================== */

class Dijkstra {
    static final int V = 5;

    int minDistance(int[] dist, boolean[] visited) {
        int min = Integer.MAX_VALUE, minIndex = -1;

        for (int v = 0; v < V; v++) {
            if (!visited[v] && dist[v] <= min) {
                min = dist[v];
                minIndex = v;
            }
        }

        return minIndex;
    }

    void shortestPath(int[][] graph, int src) {
        int[] dist = new int[V];
        boolean[] visited = new boolean[V];

        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        for (int count = 0; count < V - 1; count++) {
            int u = minDistance(dist, visited);
            visited[u] = true;

            for (int v = 0; v < V; v++) {
                if (!visited[v] &&
                        graph[u][v] != 0 &&
                        dist[u] != Integer.MAX_VALUE &&
                        dist[u] + graph[u][v] < dist[v]) {

                    dist[v] = dist[u] + graph[u][v];
                }
            }
        }

        System.out.println("\nDijkstra Shortest Path:");
        for (int i = 0; i < V; i++)
            System.out.println("Node " + i + " -> Distance " + dist[i]);
    }
}

/* ========================================================
   M5 - Merge Sort (Job Listing Sort)
======================================================== */

class MergeSort {
    void sort(int[] arr) {
        Arrays.sort(arr); // simplified
    }
}

/* ========================================================
   M6 - Greedy + DP
   Activity Selection
   0/1 Knapsack
   LIS
======================================================== */

class GreedyDP {

    void activitySelection(int[] start, int[] finish) {
        System.out.println("\nActivity Selection:");

        int i = 0;
        System.out.print("Selected Activities: " + i + " ");

        for (int j = 1; j < finish.length; j++) {
            if (start[j] >= finish[i]) {
                System.out.print(j + " ");
                i = j;
            }
        }
        System.out.println();
    }

    int knapsack(int W, int[] wt, int[] val, int n) {
        int[][] K = new int[n + 1][W + 1];

        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                if (i == 0 || w == 0)
                    K[i][w] = 0;
                else if (wt[i - 1] <= w)
                    K[i][w] = Math.max(
                            val[i - 1] + K[i - 1][w - wt[i - 1]],
                            K[i - 1][w]
                    );
                else
                    K[i][w] = K[i - 1][w];
            }
        }

        return K[n][W];
    }

    int LIS(int[] arr) {
        int n = arr.length;
        int[] lis = new int[n];
        Arrays.fill(lis, 1);

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (arr[i] > arr[j] && lis[i] < lis[j] + 1)
                    lis[i] = lis[j] + 1;
            }
        }

        int max = 0;
        for (int x : lis)
            max = Math.max(max, x);

        return max;
    }
}

/* ========================================================
   MAIN CLASS
======================================================== */

public class JobMatch {

    public static void main(String[] args) {

        /* ---------------------------
           M1 BST
        --------------------------- */

        CandidateBST bst = new CandidateBST();

        bst.insertCandidate(new Candidate(103, "Padma", 2, "Java"));
        bst.insertCandidate(new Candidate(101, "Ravi", 4, "Python"));
        bst.insertCandidate(new Candidate(105, "Sai", 3, "React"));
        bst.insertCandidate(new Candidate(102, "Keerthi", 1, "SQL"));

        bst.displayAll();

        /* ---------------------------
           M2 Fenwick Tree
        --------------------------- */

        FenwickTree ft = new FenwickTree(5);
        ft.update(1, 10);
        ft.update(2, 20);
        ft.update(3, 30);

        System.out.println("\nFenwick Tree Total Applications till Month 3: "
                + ft.query(3));

        /* ---------------------------
           M3 Graph BFS + DFS
        --------------------------- */

        Graph g = new Graph(5);

        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(2, 4);

        System.out.println();
        g.BFS(0);
        g.DFS(0);

        /* ---------------------------
           M4 Dijkstra
        --------------------------- */

        int[][] graph = {
                {0, 10, 0, 30, 100},
                {10, 0, 50, 0, 0},
                {0, 50, 0, 20, 10},
                {30, 0, 20, 0, 60},
                {100, 0, 10, 60, 0}
        };

        Dijkstra dj = new Dijkstra();
        dj.shortestPath(graph, 0);

        /* ---------------------------
           M5 Merge Sort
        --------------------------- */

        int[] jobs = {5, 2, 8, 1, 9};

        MergeSort ms = new MergeSort();
        ms.sort(jobs);

        System.out.println("\nSorted Job IDs:");
        for (int x : jobs)
            System.out.print(x + " ");

        /* ---------------------------
           M6 Greedy + DP
        --------------------------- */

        GreedyDP obj = new GreedyDP();

        int[] start = {1, 3, 0, 5, 8, 5};
        int[] finish = {2, 4, 6, 7, 9, 9};
        obj.activitySelection(start, finish);

        int[] wt = {10, 20, 30};
        int[] val = {60, 100, 120};
        int W = 50;

        System.out.println("\nKnapsack Maximum Value: "
                + obj.knapsack(W, wt, val, wt.length));

        int[] careerGrowth = {10, 22, 9, 33, 21, 50, 41, 60};

        System.out.println("Longest Increasing Subsequence: "
                + obj.LIS(careerGrowth));
    }
}