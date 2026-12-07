package Pattern_Programing;

public class Java2 {
    public static void main(String[] args) {
        //26. Remove Duplicates from Sorted Array
        int[] arr = {0,0,1,1,1,2,2,3,3,4};
        int i = 0;
        int j = 1;
        int count = 1;
        int n = arr.length;

        while (j<n){
            if(arr[i] == arr[j]){
                j++;
                continue;
            }
            arr[i+1] = arr[j];
            j++;
            i++;
            count++;
        }
        for(int m=0;m<arr.length;m++){
            System.out.print(arr[m]+" ");
        }
        System.out.println();
        System.out.println(count);


    }
}
