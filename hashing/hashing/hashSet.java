import java.util.HashSet;

public class hashSet {
    public static void main(String[] args) {
        HashSet<String> st = new HashSet<>();
        st.add("James");
        st.add("Aditi");
        st.add("Sohan");
        st.add("Carls");
        st.add("Carls");
        System.out.println(st);
        System.out.println(st.contains("James"));
        System.out.println(st.size());
        st.remove("Carls");
        System.out.println(st);

        for (String string : st) {
            System.out.println(string);
        }
    }
}
