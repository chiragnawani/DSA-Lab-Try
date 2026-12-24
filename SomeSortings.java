public class SomeSortings{
    static int [] arr = {1,2,8,10,6,4,7};
    static int n = arr.length;
    // public static void bubbleSort(){
    //     for(int i=0; i<n; i++){
    //         for(int j=0; j<n-i-1;j++){
    //             if(a[j]>a[j+1]){
    //                 int temp = a[j];
    //                 a[j] = a[j+1];
    //                 a[j+1] = temp;
    //             }
    //         }
    //     }
    // }

    // public static int[] quickSort(int [] a, int lb, int ub){
    //     if(lb<ub){
    //         int loc = partition(a, lb, ub);
    //         quickSort(a, lb, loc-1);
    //         quickSort(a,loc+1, ub);
    //     }
    //     return a;
    // }
    // public static int partition(int [] a, int lb, int ub){
    //     int pivot = a[lb];
    //     int start = lb; 
    //     int end = ub;

    //     while(start<end){
    //         while(start<ub && a[start]<=pivot ){
    //             start++;
    //         }
    //         while(a[end]>pivot){
    //             end--;
    //         }
    //         if(start<end){
    //             int temp = a[start];
    //             a[start] = a[end];
    //             a[end] = temp;
    //         }
    //     }
    //     int temp = a[lb];
    //     a[lb] = a[end];
    //     a[end] = temp;
    //     return end;
    // }


    public static int max(int a[]){
        int max = a[0];
        for(int a1: a){
            if(a1>max){
                max = a1;
            }
        }
        System.out.println("Max: "+max);
        return max;
    }
    // public static int[] countSort(int a[]){
    //     int b[] = new int[a.length];
    //     int count[] = new int[1+max(a)];
    //     for(int i=0;i<a.length;i++){
    //         count[a[i]] = count[a[i]]+1;
    //     }
    //     for(int i=1; i<count.length; i++){
    //         count[i] = count[i] + count[i-1];
    //     }
    //     for(int i=a.length-1; i>=0; i--){
    //        b[--count[a[i]]]= a[i]; 
    //     }
    //     return b;
    // }

    // public static int[] radixSort(int a[]){
    //     int max = max(a);
    //     for(int pos=1; (max/pos)>0; pos*=10){
    //         a = countSort(a,pos);
    //     }
    //     return a;
    // }
    // public static int[] countSort(int a[], int pos){
    //     int []count = new int[10];
    //     int [] b = new int[a.length];
    //     for(int i=0; i<a.length; i++){
    //         count[(a[i]/pos)%10] = count[(a[i]/pos)%10]+1;
    //     }
    //     for(int i=1; i<count.length; i++){
    //         count[i] = count[i] + count[i-1];
    //     }
    //     for(int i=a.length-1;i>=0;i--){
    //         b[--count[(a[i]/pos)%10]] = a[i];
    //     }
    //     return b;
    // }



    public static void mergeSort(int a[], int lb, int ub){

        if(lb<ub){
            int mid = (lb+ub)/2;
            mergeSort(a,lb,mid);
            mergeSort(a,mid+1,ub);
            merge(a,lb,mid,ub);
        }
    }
    public static void merge(int[]a, int lb, int mid, int ub){
        int i = lb;
        int j = mid+1;
        int k = lb;
        int [] b = new int[ub+1];

        while(i<=mid && j<=ub){
            if(a[i]<=a[j]){
                b[k] = a[i];
                i++;
            }else{
                b[k] = a[j];
                j++;
            }
            k++;
        }

        while (i <= mid) {
            b[k] = a[i];
            i++;
            k++;
        }

        while (j <= ub) {
            b[k] = a[j];
            j++;
            k++;
        }
        for (int x = lb; x <= ub; x++) {
            a[x] = b[x];
        }
    }

    public static void main(String [] args){
        // bubbleSort();
        // int [] a = quickSort(arr, 0, n-1);
        // int[] a = {0,0,2,4,1,1,3,4,2,1,2,4};
        // int []a = {432,8,530,90,88,231,11,45,677,199};
        // a = radixSort(a);
        int []a = {432,8,530,90,88,231,11,45,677,199};
        mergeSort(a, 0, a.length-1);
        for(int i: a){
            System.out.print(i +", ");
        }
    }
}