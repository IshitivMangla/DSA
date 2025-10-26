public class StrBuilder {
    public static void main(String[] args) {
        StringBuilder builder = new StringBuilder();
        // changes the same object
        for(int i = 0; i<10; i++){
            char ch = (char)('a'+i);
            builder.append(ch);
        }
        System.out.println(builder);
    }
}
