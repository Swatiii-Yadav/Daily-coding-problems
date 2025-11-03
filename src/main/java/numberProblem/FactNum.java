package numberProblem;

public class FactNum {
    public static void main(String[] args) {
        int n=5;
        int ans=1;
        for (int i=1;i<=n;i++){
            ans*=i;
        }
        System.out.println("Answer "+ans);
    }
}
