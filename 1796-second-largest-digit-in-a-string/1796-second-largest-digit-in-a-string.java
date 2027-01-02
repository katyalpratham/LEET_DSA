import java.util.*;

class Solution {
    public int secondHighest(String s) {

        ArrayList<Integer> add = new ArrayList<>();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {

                int num = ch - '0';

                if (!add.contains(num)) {
                    add.add(num);
                }
            }
        }

        if (add.size() < 2) {
            return -1;
        }

        Collections.sort(add);

        return add.get(add.size() - 2);
    }
}