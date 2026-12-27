class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder sb = new StringBuilder();

        int idx = 0;
        
        while (true) {
            char target = ' ';

            for (int i=0; i < strs.length; i++) {
                String current = strs[i];

                if (current.length() <= idx) {
                    return sb.toString();
                }

                if (i == 0) {
                    target = current.charAt(idx);
                    continue;
                } 
                if (target != current.charAt(idx)) {
                    return sb.toString();
                }
            }
            sb.append(target);
            idx++;
        }
    }
}

