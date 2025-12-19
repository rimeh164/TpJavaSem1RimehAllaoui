import java.util.Scanner;

public class correction3 {
    static Scanner sc=new Scanner(System.in);
    /*1: */
    public static int lecturen(){
        int n;
        do {
            System.out.println("donner la taille");
            n=sc.nextInt();
        } while (n<=0);
        return n;
    }
    /*2: */
    public static void Remplir( int n, int[] t) {
        System.out.println("saisir"+n+"entiers positive");
        for (int i = 0; i < n; i++) {
            do {
                System.out.println("donner t["+i+"]");
                t[i]=sc.nextInt();
            } while (t[i]<=0);
        }
    }
    /*3: */
    public static int[] creetpair( int[] t) {
        int count=0;
        for (int i = 0; i < t.length; i++) {
            if (t[i]%2==0) {
                count++;
            }
        }
        int[]tpair=new int[count];
        int j=0;
        for (int i = 0; i < t.length; i++) {
            if (t[i]%2==0) {
                tpair[j]=t[i];
                j++;
            }
        }
        return tpair;
    }
    /*4: */
    public static int[] creetimpair( int[] t) {
        int count=0;
        for (int i = 0; i < t.length; i++) {
            if (t[i]%2!=0) {
                count++;
            }
        }
        int[]timpair=new int[count];
        int j=0;
        for (int i = 0; i < t.length; i++) {
            if (t[i]%2==0) {
                timpair[j]=t[i];
                j++;
            }
        }
        return timpair;
    }
    public static void main(String[] args) {
        int n=lecturen();
        int[] t=new int[n];
        Remplir(n, t);
    }
}
