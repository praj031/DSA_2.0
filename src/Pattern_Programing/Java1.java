package Pattern_Programing;

public class Java1 {
    public static void main(String[] args) {

        int[] arr = {7,11,2,15};
        int target = 9;
        for(int i=0;i<arr.length;i++){
            int result = target - arr[i];
            for(int j=0;j<arr.length;j++){
                if(arr[j] == result){
                    System.out.println(arr[i]+" "+arr[j]);
                }
            }
        }
        

    }
}
