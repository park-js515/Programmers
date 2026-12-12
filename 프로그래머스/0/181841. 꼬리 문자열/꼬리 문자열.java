class Solution {
    public String solution(String[] str_list, String ex) {
        StringBuilder sb = new StringBuilder();
        for (String st : str_list) {
            if (!st.contains(ex)) {
                sb.append(st);
            }
        }
        
        return sb.toString();
    }
}