import java.util.ArrayList;

public class RecSubset {

    static void subSeq(String str, String subStr){
        if (str.isEmpty()) {
            System.out.println(subStr);
            return;
        }
        char ch = str.charAt(0);
        subSeq(str.substring(1), subStr+ch);
        subSeq(str.substring(1), subStr);
    }

    static ArrayList<String> subSeqR(String str, String subStr){
        if (str.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(subStr);
            return list;
        }
        char ch = str.charAt(0);
        ArrayList<String> left = subSeqR(str.substring(1), subStr+ch);
        ArrayList<String> right = subSeqR(str.substring(1), subStr);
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

    
    static void permutations(String str, String subStr){
        if (str.isEmpty()) {
            System.out.println(subStr);
            return;
        }

        char ch = str.charAt(0);

        for (int i = 0; i < subStr.length(); i++) {
            String f = subStr.substring(0,i);
            String s = subStr.substring(i,subStr.length());
            permutations(str.substring(1), f+ch+s);
        }
    }

    static ArrayList<String> permutationsR(String str, String subStr){
        if (str.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(subStr);
            return list;
        }
        char ch = str.charAt(0);
        
        ArrayList<String> ans = new ArrayList<>();

        for (int i = 0; i < subStr.length(); i++) {
            String f = subStr.substring(0,i);
            String s = subStr.substring(i,subStr.length());
            ans.addAll(permutationsR(str.substring(1), f+ch+s));
        }
        return ans;
    }

    public static void main(String[] args) {
        
    }
}
