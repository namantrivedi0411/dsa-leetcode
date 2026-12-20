class Solution {
    public int maxCoins(int[] piles) {
        Arrays.sort(piles);
        int y=piles.length-2;
        int b=0;
        int coins=0;
        while(b<y){
            coins+=piles[y];
            y-=2;
            b++;
        }
        return coins;
    }
}
