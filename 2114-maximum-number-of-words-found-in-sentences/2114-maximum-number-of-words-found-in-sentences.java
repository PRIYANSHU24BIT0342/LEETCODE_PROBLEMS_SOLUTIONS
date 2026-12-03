class Solution {
    public int mostWordsFound(String[] sentences) {
        int max=0;
        for(int i =0;i<sentences.length;i++){
            String[] words =sentences[i].split(" ");
            int length = words.length;
            max=Math.max(length,max);
        }
        
    return max;
    }
}