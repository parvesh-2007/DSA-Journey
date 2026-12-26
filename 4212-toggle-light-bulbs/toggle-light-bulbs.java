class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i< bulbs.size(); i++){
            if(map.containsKey(bulbs.get(i))){
                map.remove(bulbs.get(i));
            } else{
                map.put(bulbs.get(i), 1);
            }
        }
        List<Integer> ans = new ArrayList<>(map.keySet());
        Collections.sort(ans);
        return ans;
        
    }
}