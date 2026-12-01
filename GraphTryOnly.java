import java.util.*;
public class GraphTryOnly{
    int n;
    int [][] adj;
    boolean[] visited;

    GraphTryOnly(int n){
        this.n = n;
        adj = new int[n][n];
    }

    void displayMatrix() {

        System.out.println("\nAdjacency Matrix:");

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {
                System.out.print(adj[i][j] + " ");
            }

            System.out.println();
        }
    }

    void bfs(int start){
        System.out.println("\nBFS Traversal:");
        Queue<Integer> q = new LinkedList<>();
        visited = new boolean[n];
        visited[start] = true;
        q.add(start);
        while(!q.isEmpty()){
            int current = q.remove();
            System.out.print(current + " ");

            for(int i=0; i<n; i++){
                if(adj[current][i] == 1 && !visited[i]){
                    visited[i] = true;
                    q.add(i);
                }
            }
        }
    }

    void dfs(int start){
        visited = new boolean[n];
        System.out.println("\nDFS Traversal:");
        dfsHelper(start);
    }
    void dfsHelper(int v){
        visited[v] = true;
        System.out.print(v + " ");
        for(int i=0; i<n; i++){
            if (adj[v][i] == 1 && !visited[i]) {

                dfsHelper(i);
            }
        }
    }
    
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        GraphTryOnly g = new GraphTryOnly(4);
        int e = 4;

        System.out.print("Enter Edges(V1 V2)");
        for(int i = 0; i<e; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();

            g.adj[u][v] = 1;
            g.adj[v][u] = 1;
        }
    }
}