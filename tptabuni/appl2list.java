import java.util.ArrayList;
import java.util.Scanner;

public class appl2list {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int nl;
        int nc;
        do {
            System.out.println("donner valeur pour nl");
            nl=sc.nextInt();
        } while (nl>30);
        do {
            System.out.println("donner valeur pour nc");
            nc=sc.nextInt();
        } while (nc>30);
        ArrayList<ArrayList<Integer>> m=new ArrayList<>();/*list fy ost list 5ater 3enna matrice */
        for (int i = 0; i < nl; i++) {
            ArrayList <Integer> ligne =new ArrayList<>();/*hazina list o5ra*/
            for (int j = 0; j < nc; j++) {
                ligne.add(sc.nextInt());/*3abina list jdida */
                m.add(ligne);/*7atinaha fyl matrice m */
            }
        }
        int somme=0; long produit=1;int taille=nl*nc;
        for (int i = 0; i <nl ; i++) {
            for (int j = 0; j < nc; j++) {
                int val=m.get(i).get(j);/*ihez fy kol mara case men list m*/
                somme=somme+val;
                produit=produit*val;
            }
        }
        double moyenne= (double) somme/taille;
        System.out.println("la somme ="+somme+" la produit ="+produit+" la moyenne ="+moyenne);
    }
}
