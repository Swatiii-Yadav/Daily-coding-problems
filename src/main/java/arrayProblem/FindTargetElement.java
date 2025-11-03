package arrayProblem;

import java.util.Scanner;

public class FindTargetElement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int []arr={5,6,22,1,90,6};
        System.out.println("Enter target element");
        int target=sc.nextInt();
        for (int i=0;i<arr.length;i++){
            if (arr[i]==target){
                System.out.println(target +" found at "+i);
            }
        }

    }
}
