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

    static boolean is_bipartite(ArrayList<edge>graph[]){
        int n=graph.length;
        int col[]=new int[n];
        for(int i=0;i<col.length;i++){
            col[i]=-1;
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            if(col[i]==-1){
                q.add(i);
                col[i]=0;
                while(q.size()!=0){
                    int curr=q.remove();
                    for(int j=0;j<graph[curr].size();j++){
                        edge e=graph[curr].get(j);
                        if(col[e.d]==-1){
                            int nextcol;
                            if(col[curr]==0){
                                nextcol=1;
                            }
                            else{
                                nextcol=0;
                            }
                            col[e.d]=nextcol;
                            q.add(e.d);
                        }
                        else if(col[e.d]==col[curr]){
                            return false;
                        }

                    }
                }
            }
        }
        return true;
    }

    

    public static void main(String[] args) {
        int v = 7;
        ArrayList<edge>[] graph = new ArrayList[v];// starting la graph array madhe null value ahet
        create_graph(graph);
        System.out.println(is_bipartite(graph));
    }

}
