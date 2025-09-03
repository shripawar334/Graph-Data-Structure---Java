import java.util.*;

public class graph {

    static class edge { // structure of edge
        int s;
        int d;

        // int w;
        edge(int s, int d) {
            this.s = s;
            this.d = d;
            // this.w=w;
        }
    }

    static void create_graph(ArrayList<edge>[] graph) {
        for (int i = 0; i < graph.length; i++) { // each index var empty arraylist initialize keli
            graph[i] = new ArrayList<>();
        }
        graph[0].add(new edge(0,1));
        graph[0].add(new edge(0,2));

        graph[1].add(new edge(1,0));
        graph[1].add(new edge(1,3));

        graph[2].add(new edge(2,0));
        graph[2].add(new edge(2,4));

        graph[3].add(new edge(3,1));
        graph[3].add(new edge(3,4));
        graph[3].add(new edge(3,5));

        graph[4].add(new edge(4,2));
        graph[4].add(new edge(4,3));
        graph[4].add(new edge(4,5));

        graph[5].add(new edge(5,3));
        graph[5].add(new edge(5,4));
        graph[5].add(new edge(5,6));

        graph[6].add(new edge(6,5));
    }

    static boolean detect_cycle(ArrayList<edge> graph[]) {
        boolean vis[] = new boolean[graph.length];
        for (int i = 0; i < graph.length; i++) {
            if (vis[i] == false) {
                if (detect_cycle_util(graph, vis, i, -1)) {
                    return true;
                }
            }
        }
        return false;
    }

    static boolean detect_cycle_util(ArrayList<edge> graph[], boolean vis[], int curr, int parent) {
        vis[curr] = true;

        for (int i = 0; i < graph[curr].size(); i++) {
            edge e = graph[curr].get(i);
            // case 3
            if (vis[e.d] == false ) {
                if( detect_cycle_util(graph, vis, e.d, curr)){
                        return true;
                }
                
            }
            // case-1
            else if (vis[e.d] == true && e.d != parent) {
                return true;
            }
            // case 2 -in this case we cannot predict the cycle in the graph-continue

        }
        return false;
    }

    static void bfs(ArrayList<edge> graph[]) {
        boolean vis[] = new boolean[graph.length];
        for (int i = 0; i < graph.length; i++) {
            if (vis[i] == false) {
                bfsUtil(graph, vis);
            }
        }
    }

    static void bfsUtil(ArrayList<edge>[] graph, boolean vis[]) {
        Queue<Integer> q = new LinkedList<>();

        q.add(0);
        while (q.size() != 0) {
            int curr = q.remove();
            if (vis[curr] == false) {
                System.out.println(curr + " ");
                vis[curr] = true;
                for (int i = 0; i < graph[curr].size(); i++) {
                    edge e = graph[curr].get(i);
                    q.add(e.d);
                }
            }
        }
    }

    static void dfs(ArrayList<edge> graph[]) {
        boolean vis[] = new boolean[graph.length];
        for (int i = 0; i < graph.length; i++) {
            if (vis[i] == false) {
                dfsUtil(graph, i, vis);
            }
        }
    }

    static void dfsUtil(ArrayList<edge> graph[], int curr, boolean visited[]) {
        System.out.println(curr);
        visited[curr] = true;
        for (int i = 0; i < graph[curr].size(); i++) {
            edge e = graph[curr].get(i);
            if (visited[e.d] == false) {
                dfsUtil(graph, e.d, visited);
            }
        }

    }

    static boolean has_path(ArrayList<edge> graph[], int src, int dest, boolean visited[]) {

        if (src == dest) {
            return true;
        }
        visited[src] = true;

        for (int i = 0; i < graph[src].size(); i++) {
            edge e = graph[src].get(i);
            if (visited[e.d] == false && has_path(graph, e.d, dest, visited)) {

                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int v = 7;
        ArrayList<edge>[] graph = new ArrayList[v];// starting la graph array madhe null value ahet
        create_graph(graph);
        // bfs(graph);
        // boolean arr[] = new boolean[v];
        // dfs(graph, 0, arr);
        // boolean ans = has_path(graph, 0, 7, arr);
        // System.out.println(ans);
        System.out.println(detect_cycle(graph));
    }

}