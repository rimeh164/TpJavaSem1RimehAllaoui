import java.util.Scanner;

public class application3 {
    static Scanner sc=new Scanner(System.in);
    public static int lectureN (){
        int n;
        System.out.println("donner un entier n:");
        n=sc.nextInt();
        while (n<0) {
            System.out.println("donner un entier n:");
            n=sc.nextInt();
        }
        return n;
    }
    public static int [] RemplirTAB (int n) {
        int [] T=new int[n];
        for (int i = 0; i < n; i++) {
            T[i]=sc.nextInt();
            while (T[i]<0) {
                T[i]=sc.nextInt();
            }
        }
        return T;
    }
    public static int [] CreerTpaire (int n,int[] T) {
        int ln=0;
        for (int j = 0; j < n; j++) {
            if (T[j]%2==0) {
                ln++;
            }
        }
        int a=0;
       int [] T_pair=new int[ln];
        for (int i = 0; i < n; i++) {
            if (T[i]%2==0) {
                T_pair[a]=T[i];a++;
            }
        }
        return T_pair;
    } 
    public static int [] CreerTimpaire (int n,int[] T) {
        int l=0;
        for (int j = 0; j < n; j++) {
            if (T[j]%2==0) {
                l++;
            }
        }
        int [] T_impair=new int[l];
        int k=0;
        for (int i = 0; i < n; i++) {
            if (T[i]%2!=0) { 
               T_impair[k]=T[i];
               k++;
            }
        }
        return T_impair;
    }
    public static void AfficherTAB (int[] T) {
        if (T.length == 0) {
            System.out.println("Le tableau est vide");
        }
        if (T.length != 0) {
            for (int i = 0; i <T.length; i++) {
            System.out.println("T["+i+"]="+T[i]);
        }
    }
}
    public static void main(String[] args) {
        int n;
        n=lectureN ();
        int [] T=RemplirTAB (n);
        int [] T_pair=CreerTpaire (n,T);
        int [] T_impair=CreerTimpaire (n,T);
        System.out.println("tableau T est ");
        AfficherTAB (T);
        System.out.println("tableau T_pair est ");
        AfficherTAB (T_pair);
        System.out.println("tableau T_impair est ");
        AfficherTAB (T_impair);
    }
}
