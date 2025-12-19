import java.util.ArrayList;
import java.util.Scanner;
public class application3list {
    static Scanner sc=new Scanner(System.in);
    public static int lecture (){
        int n;
        System.out.println("donner un entier n:");
        n=sc.nextInt();
        while (n<0) {
            System.out.println("donner un entier n:");
            n=sc.nextInt();
        }
        return n;
    }
    public static void Remplir(int n,ArrayList<Integer> t) {
        for (int i = 0; i < n; i++) {
            do{
                t.add(sc.nextInt());
            } while (t.get(i)<=0);
        }
    }
    public static ArrayList<Integer> Tpaire (ArrayList<Integer> t) {
        ArrayList<Integer> tpaire=new ArrayList<>();
        for (int i = 0; i < t.size(); i++) {
            if (t.get(i)%2==0) {
                tpaire.add(t.get(i));
            }
        }
        return tpaire;
    } 
    public static ArrayList<Integer> Timpaire (ArrayList<Integer> t) {
        ArrayList<Integer> timpaire=new ArrayList<>();
        for (int i = 0; i < t.size(); i++) {
            if (t.get(i)%2!=0) { 
                timpaire.add(t.get(i));
            }
        }
        return timpaire;
    } 
     public static void Afficher (ArrayList<Integer> t) {
        System.out.println(t);
    }

    public static void main(String[] args) {
       int n=lecture();
       ArrayList<Integer> t=new ArrayList<>();
       Remplir(n,t);
       ArrayList<Integer> tpair=Tpaire(t);
       ArrayList<Integer> timpair=Timpaire(t);
       System.out.println("tableau t est");
       Afficher(t);
       System.out.println("tableau tpaire est");
       Afficher(tpair);
       System.out.println("tableau timpaire est");
       Afficher(timpair);
    }
}
