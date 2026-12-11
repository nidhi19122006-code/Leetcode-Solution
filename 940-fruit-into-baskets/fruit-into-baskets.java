class Solution {
    public int totalFruit(int[] fruits) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int maxFruit = 0;
        int left = 0;
        for(int right=0; right<fruits.length; right++){
            int currentFruit = fruits[right];
            map.merge(currentFruit, 1, Integer::sum);

        while(map.size()>2){
            int leftFruit = fruits[left];
            left++;

        if (map.merge(leftFruit, -1, Integer::sum) == 0) {
                    map.remove(leftFruit);
                }
        }
         maxFruit = Math.max(maxFruit,right-left+1);
        }
        return  maxFruit;      
    }
}