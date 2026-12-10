// find the occurrence of each character in a string

public class Occurrence {
    public static void main(String[] args) {
        String s = "programming";
        String d = "";
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!d.contains(ch + "")) {
                int count = 0;
                for (int j = 0; j < s.length(); j++) {
                    if (ch == s.charAt(j)) {
                        count++;
                    }
                }
                System.out.println(ch + " -> " + count);
                d += ch;
            }
        }
    }
}