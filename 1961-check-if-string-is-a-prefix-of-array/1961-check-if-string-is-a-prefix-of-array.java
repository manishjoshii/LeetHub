class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String newStr = "";
        for(String str: words){
            newStr += str;
            if(s.equals(newStr)){
                return true;
            }  
        }
        return s.equals(newStr);
    }
}