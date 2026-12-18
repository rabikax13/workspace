// public class palindrome {
//     public static void main (String[]args){
//         String s="madam";
//         String reverse="";
//         for(int i=s.length()-1;i>=0;i--){
//             reverse=reverse+s.charAt(i);
//         }
//         if(s.equals(reverse)) System.out.println("palindrome");
//         else System.out.println("not");
//     }
// }

//optimal : two pointers.

public class palindrome {
     public static void main (String[]args){
        String s="madam";
        int left=0;
        int right=s.length()-1;
        boolean isPalindrome=true;
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                isPalindrome=false;
                break;
            }
            left++;
            right--;
        }
        if(isPalindrome){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not");
        }
     }
}