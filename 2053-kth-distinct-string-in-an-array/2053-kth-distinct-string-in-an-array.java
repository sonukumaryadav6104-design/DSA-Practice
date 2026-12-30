class Solution {
    public String kthDistinct(String[] arr, int k) {

        List<String> distinct = new ArrayList<>();
        Set<String> duplicates = new HashSet<>();
        
        for (String s : arr) {

            if (duplicates.contains(s)) {
                continue; 
            }
            
            if (distinct.contains(s)) {
                distinct.remove(s); 
                duplicates.add(s);  
            } else {
                distinct.add(s);    
            }
        }
        
        if (k <= distinct.size()) {
            return distinct.get(k - 1);
        }
        
        return "";

    }
}