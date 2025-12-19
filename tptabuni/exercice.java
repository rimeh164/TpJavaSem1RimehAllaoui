import java.util.ArrayList;

public class exercice {
    public static void main(String[] args) {
        ArrayList<String> langage=new ArrayList<>();
        langage.add("PHP");
        langage.add("java");
        langage.add("c++");
        langage.add("python");
        System.out.println(langage);
        langage.set(0, "Pascal");
        String elem=langage.get(2);
        langage.remove(1);
        langage.remove(4);
        langage.set(3, "c#");
    }
}
