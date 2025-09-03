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

    static void topsort(ArrayList<edge>graph[]){
        boolean vis[]=new boolean[graph.length];
        Stack<Integer> s=new Stack<>();
        for(int i=0;i<graph.length;i++){
            if(vis[i]==false){
                topsort_util(graph,i,vis,s);
            }
        }

        while(s.size()!=0){
            System.out.print(s.pop()+" ");
        }
    }

    static void topsort_util(ArrayList<edge>[]graph,int curr,boolean[]vis,Stack<Integer>s){
        vis[curr]=true;
        for(int i=0;i<graph[curr].size();i++){
            edge e=graph[curr].get(i);
            if(vis[e.d]==false){
                topsort_util(graph, e.d, vis, s);
            }
        }
        s.push(curr);
    }
    public static void main(String[] args) {
        int v = 7;
        ArrayList<edge>[] graph = new ArrayList[v];// starting la graph array madhe null value ahet
        create_graph(graph);
        topsort(graph);
        
    }

}
