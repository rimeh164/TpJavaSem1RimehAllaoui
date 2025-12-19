import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Scanner;

public class tdcoll {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<String> livres=new ArrayList<>();
        int n;
        do {
            System.out.println("donner n: ");
            n=sc.nextInt();
        } while (n<3);
        String nomliv;
        for (int i = 0; i < n; i++) {
            System.out.println("donner le nom de livre"+(i+1));
            nomliv=sc.next();
            livres.add(nomliv);
        }
        Collections.sort(livres);
        System.out.println("les livres sont "+ livres);
        Iterator<String>it=livres.iterator();
        for (int i = 0; i < n; i++) {
            while (it.hasNext()) {
                if (livres.get(i).startsWith("A") || livres.get(i).startsWith("a")) {
                    it.remove(i);
                }
            }
        }
    }
}