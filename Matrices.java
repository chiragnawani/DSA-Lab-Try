import java.util.*;
class theMatrix{
    int m[][];
    int n = 4;
    void display(int a[][]){
        for(int i=0; i<n; i++){
            for(int j =0; j<n; j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
    }

    int[][] mul(int a[][], int b[][]){
        int result[][] = new int[n][n];
        for(int i=0; i<n; i++){
            for(int j=0; j<n;j++){
                int sum = 0;
                for(int k=0; k<n; k++){
                    sum += a[i][k]*b[k][j];
                }
                result[i][j] = sum;
            }
        }
        return result;
    }
}

class LowerTriangularMatrix{
    Scanner sc = new Scanner(System.in);
    int n = 4;
    int a[] = new int[(n*(n+1))/2];

    int map(int i, int j){
        return((i*(i+1)/2)+j);
    }
    void read(){
        for(int i=0;i<n;i++){
            for(int j=0; j<n;j++){
                if(i>=j){
                    a[map(i,j)] = sc.nextInt();
                }
            }
        }
    }
    
    void display(){
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i>=j){
                    System.out.print(a[map(i,j)]+ " ");
                }else{
                    System.out.print("0"+" ");
                }
            }
            System.out.println();
        }
    }
}
public class Matrices{
    public static void main(String[] args){
        int[][] a = {{1,2,3,4},{4,3,2,1},{5,6,7,8},{8,7,6,5}};
        theMatrix m = new theMatrix();
        m.display(a);
        int result[][] = m.mul(a,a);
        m.display(result);
        LowerTriangularMatrix l = new LowerTriangularMatrix();
        l.read();
        l.display();
    }
}