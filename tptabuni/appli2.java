import java.util.Scanner;

public class appli2 {
    public static void main(String [] args) {
        Scanner sc=new Scanner(System.in);
        int n1;
        int n2;
      
        do {
            System.out.println("donner valeur pour n1");
            n1=sc.nextInt();
        } while (n1>30);
        do {
            System.out.println("donner valeur pour n2");
            n2=sc.nextInt();
        } while (n2>30);
        int [][] M=new int[n1][n2];
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < n2; j++) {
                System.out.println("donner une entier");
                M[i][j]=sc.nextInt();
            }
        }
        int s=0;int p=1;int moy=0;
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < n2; j++) {
                s=s+M[i][j];
                p=p*M[i][j];
            }
        }
        moy=s/(n1*n2);
        System.out.println("la somme ="+s+"la produit ="+p+"la moyenne ="+moy);
    }
}
