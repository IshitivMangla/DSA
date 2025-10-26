import java.util.ArrayList;

public class RecSubsets {

    // static void subSeq(String str, String subStr){
    //     if (str.isEmpty()) {
    //         System.out.println(subStr);
    //         return;
    //     }
    //     char ch = str.charAt(0);
    //     subSeq(str.substring(1), subStr+ch);
    //     subSeq(str.substring(1), subStr);
    // }
    static ArrayList<String> subSeq(String str, String subStr){
        if (str.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(subStr);
            return list;
        }
        char ch = str.charAt(0);
        ArrayList<String> left = subSeq(str.substring(1), subStr+ch);
        ArrayList<String> right = subSeq(str.substring(1), subStr);
        left.addAll(right);
        return left;
    }

    static ArrayList<String> subSeqAscii(String str, String subStr){
        if (str.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(subStr);
            return list;
        }
        char ch = str.charAt(0);
        ArrayList<String> left = subSeqAscii(str.substring(1), subStr+ch);
        ArrayList<String> mid = subSeqAscii(str.substring(1), subStr);
        ArrayList<String> right = subSeqAscii(str.substring(1), subStr+(ch+0));
        left.addAll(mid);
        left.addAll(right);
        return left;
    }
    public static void main(String[] args) {
        ArrayList<String> list = subSeqAscii("abc", "");
        System.out.println(list);
    }
}
