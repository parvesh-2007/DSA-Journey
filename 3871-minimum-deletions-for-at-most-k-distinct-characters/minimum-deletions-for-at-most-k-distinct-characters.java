class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(int i = 0; i<s.length(); i++){
            char ch = s.charAt(i);
            freq[ch - 'a']++;
        }
        Arrays.sort(freq);
        int deletions = 0;
        for(int i = 0; i<26-k; i++){
            deletions += freq[i];
        }
         return deletions;
        

        
    }
}