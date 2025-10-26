public class Rec4 {

    static String skipStr(String str, String word){
        if (str.isEmpty()){
            return "";
        }
        if (str.startsWith(word)) {
            return skipStr(str.substring(word.length()), word);
        }
        else {
            return str.charAt(0) + skipStr(str.substring(1), word);
        }
    }

    public static String skipChar(String str, char c){
        return skipChar(str, c, new StringBuilder(), 0);
    }

    private static String skipChar(String str, char c, StringBuilder sb, int i){
        if (i==str.length()) {
            return sb.toString();
        }
        if (str.charAt(i) != c) {
            sb.append(str.charAt(i));
        }
        return skipChar(str, c, sb, i+1);
    }
    public static void main(String[] args) {
        
        String str = "hellohello";
        // str = skipChar(str, 'h');
        // System.out.println(str);
        String str2 = skipStr(str, "llo");
        System.out.println(str2);
    }
}
