class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        for(int j = 0; j<words.length; j++){
            for(int k = 0; k<words[j].length(); k++){
                if(i>= s.length() || s.charAt(i) != words[j].charAt(k)){
                    return false;
                }
                i++;
            }
            if(i== s.length()){
                return true;
            }
            
        }
        return false;
        
    }
}