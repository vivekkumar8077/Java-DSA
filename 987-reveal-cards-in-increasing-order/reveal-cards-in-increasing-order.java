class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        Arrays.sort(deck);
        Queue<Integer> queue = new LinkedList<>();
        for(int i = 0; i < deck.length; i++){
            queue.add(i);
        }
        int ans[] = new int[deck.length];
        for(int card : deck){
            int indx = queue.poll();
            ans[indx] = card;
            if(!queue.isEmpty()){
                queue.add(queue.poll());
            }
        }
        return ans;
    }
}