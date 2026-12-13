class Solution {
    public String replaceDigits(String s) {
        StringBuilder res = new StringBuilder();

        for(int i = 0; i < s.length(); i++){
            if(i % 2 != 0){
                res.append(shift(s.charAt(i-1), Character.getNumericValue(s.charAt(i))));
            }
            else res.append(s.charAt(i));
        }
        return res.toString();
    }
    public char shift(char c, int x){
        char ch = (char) (c + x);
        return ch;
    }
}