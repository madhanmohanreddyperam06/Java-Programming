// find the longest substring in a string which has no repeated characters

public class SubString2 {
    public static void main(String[] args) {
        String s = "Program";
        String max = "";
        for (int i = 0; i < s.length(); i++) {
            String st = s.charAt(i)+"";
            for (int j = i+1; j < s.length(); j++){
                char ch = s.charAt(j);
                if(st.contains(ch+"")) break;
                else{
                    st += ch;
                    if(st.length()>max.length())
                        max = st;
                }
            }
        }
        System.out.println(max);
    }
}
