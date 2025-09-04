import java.util.*;

public class MergeArrss {

        public static void printArr(int a[], int b[]) {
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        for (int j = 0; j < b.length; j++) {
            System.out.print(b[j] + " ");
        }
    }

     public static void mergeArrays(int a[], int b[]) {
    int left=a.length-1;
    int right=0;
    while(left>=0 && right<b.length){
    
        if(a[left]>b[right]){
            //swap
            int temp=b[right];
        b[right]=a[left];
        a[left]=temp;
        left--;
        right++;
        }else{
            break;
        }
    }
    Arrays.sort(a);
    Arrays.sort(b);
    }

    public static void main(String[] args) {
        int a[]={2,4,7,10};
        int b[]={2,7};
        mergeArrays(a,b);
        printArr(a, b);

    }
}
