package arrayProblem;

import java.util.Scanner;

public class MinElement {
    public static void main(String[] args) {
        int []arr={5,6,22,1,90,6};
        int max=arr[0];
        for (int i=0;i<arr.length;i++){
            if (arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println(max);
    }
}
