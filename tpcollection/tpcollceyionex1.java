import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Scanner;
public class tpcollceyionex1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        //declaration arraylist
        ArrayList <Integer> notes= new ArrayList<>();
        //saisir n>0
        int n;
        do {
            System.out.println("donner n :");
            n=sc.nextInt();
        } while (n<=0);
        //ajoute les notes (0<n<20) a arraylist
        int  note;
        for (int i = 0; i < n; i++) {
            do {
                System.out.println("donner le "+i+" note : ");
                note=sc.nextInt();
            } while (note<0 || note>20);
            notes.add(note);
        }
        //affichage avec iterator
        Iterator <Integer> it=notes.iterator();
        System.out.println("le tableau contient :");
        while (it.hasNext()) {
            System.out.println(it.next()+" ");
        }
        //affiche max et moyenne
        System.out.println("le max egale : "+ Collections.max(notes));
        double somme=0;
        for (int nb : notes){
            somme +=nb;
        }
        double moyenne =somme/notes.size();
        System.out.println("moyenne ="+moyenne);
        //supprimer une note donnée par l'utilisateur
        int un;
        System.out.println("donner une note :");
        un=sc.nextInt();
            if (notes.contains(un)) {
                notes.remove(Integer.valueOf(un));
            }
            else{
                
                System.out.println("la note ne trouve pas");
            }
        System.out.println("la liste devient :"+notes);
        //trier
        Collections.sort(notes);
        System.out.println("la tableau triee :"+notes);
        //supprimer une note
        it=notes.iterator();
        while (it.hasNext()) {
            if (it.next() >18) it.remove();
        }
        System.out.println("liste après supprission devient "+notes);
    }
}
