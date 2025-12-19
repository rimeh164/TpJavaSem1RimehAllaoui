import java.util.Scanner;
public class appl5 {
    public static void main(String [] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        do {
            System.out.println("donner n ");
        n=sc.nextInt();
        } while (n<0);
        int[] T=new int[n];
        int l=0;
        int[] T1=new int[l];
        int k=0;
        int[] T2=new int[k];
        for (int i = 0; i < n; i++) {
            System.out.println( "donner la valeur de t["+i+"]");
            T[i]=sc.nextInt();
            while (T[i]<0) {
                System.out.println( "donner la valeurde t["+i+"]");
                T[i]=sc.nextInt();
            }
            if (T[i]%2==0) {
                l++;
                T1[l]=T[i];
            }
            else{
                k++;
                T2[k]=T[i];
            }
        }
   }
}