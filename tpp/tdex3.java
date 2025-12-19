package tpp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
public class tdex3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        /*ajouter un element */
        HashMap<String, ArrayList<Integer>> etudiant=new HashMap<>();
        ArrayList<Integer> tt=new ArrayList<>();
        String nom;
        System.out.println("donner nom de l'etudiant:");
        nom=sc.next();
        int n;
        do {
            System.out.println("donner le nombre de note:");
            n=sc.nextInt();
        } while (n<0);
        int note;
        for (int i = 0; i < n; i++) {
            do {
                System.out.println("donner le "+i+":");
                note=sc.nextInt();
            } while (note<0 || note>20);
            tt.add(note);
        }
        etudiant.put(nom, tt);
        System.out.println(etudiant);
        /*ajouter une note a un etudiant donné */
        String nomdonne;
        System.out.println("donner le nom :");
        nomdonne=sc.nextLine();
        int note2;
        if (etudiant.containsKey(nomdonne)) {
            do {
                System.out.println("donner le note pour l'ajouter:");
                note2=sc.nextInt();
            } while (note2<0 || note2>20);
            etudiant.get(nomdonne).add(note2);
        }
        else{
            System.out.println("l'etudiant inrouvable");
        }
        /*calculer la moyenne */
        String newnom;
        System.out.println("donner le nom :");
        newnom=sc.nextLine();
        if (etudiant.containsKey(newnom)) {
            ArrayList<Integer> newlist=etudiant.get(newnom);
            float somme=0;
            for (int s : newlist) {
                somme+=s;
            }
            System.out.println("le moyenne ="+somme/newlist.size());
        }
        else{System.out.println("l'etudiant inrouvable");}
        /*trouver l"etudiant ayant la meilleure moyenne */
        for( String key : etudiant.keySet()){
            ArrayList<Integer> newlist1=etudiant.get(key);
            int s1=0;
            double bestmoy=-1;
            String bestnom="";
            for(int a : newlist1){
                s1=a;
                double moy1=s1/newlist1.size();
                if (moy1>bestmoy) {
                    bestmoy=moy1;
                    bestnom=key;
                }
            }
            System.out.println("le best nom est "+bestnom);
        }
        etudiant.forEach((e,L)->System.out.println("l'etudiant "+e+" a les notes "+L));
    }
}