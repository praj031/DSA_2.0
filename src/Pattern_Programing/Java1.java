package Pattern_Programing;

import java.util.Arrays;

public class Java1 {
    public static void main(String[] args) {
        //167. Two Sum II - Input Array Is Sorted
        int[] arr = {7,11,2,15};
        int target = 9;
//        for(int i=0;i<arr.length;i++){
//            int result = target - arr[i];
//            for(int j=0;j<arr.length;j++){
//                if(arr[j] == result){
//                    System.out.println(arr[i]+" "+arr[j]);
//                }
//            }
//        }


        int[] sortedArr = Arrays.stream(arr).sorted().toArray();
        int first = 0;
        int last = sortedArr.length - 1;
        int sum = 0;
        while (first < last) {
            sum = sortedArr[first] + sortedArr[last];
            if (sum == target) {
                System.out.println(sortedArr[first] + " " + sortedArr[last]);
                break;
            } else if (sum < target) {
                first++;
            } else {
                last--;
            }
        }


    }
}
