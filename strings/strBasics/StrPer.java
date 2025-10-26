public class StrPer {
    public static void main(String[] args) {
        String ser = "";
        // create a seperate object every time object is changed
        for(int i = 0; i<10; i++){
            char ch = (char)('a'+i);
            ser += ch;
        }

        System.out.println(ser);
    }
}
