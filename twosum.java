public class twosum {
    public static void main(String[] args) {
        int target = 9;
        int[] arr={5,7,2,5};
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==target){
                    System.out.println(i+","+j);
                    return;
                }
            }
        }
        System.out.println("no pair found");
    }
}
