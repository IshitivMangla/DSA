import java.util.ArrayList;

public class RecPer {

    static ArrayList<String> subSeq(String str, String subStr){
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
            ans.addAll(subSeq(str.substring(1), f+ch+s));
        }
        return ans;
    }
    public static void main(String[] args) {
        
    }
}
