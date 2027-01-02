class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        List<Integer> li =new ArrayList<>();
        for(int i = 0;i < n;i++){

            if (Character.isDigit(s.charAt(i))) {
                
                int ch = s.charAt(i) - '0';

                if(!li.contains(ch)){
                    li.add(ch);
                }
            }
            
        }
        Collections.sort(li);
        int l = li.size();
        
        if (l < 2) {
            return -1;
        }

        return li.get(l-2);
    }
}