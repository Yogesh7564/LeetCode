class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        StringBuilder result = new StringBuilder();

        for(String word : words){
            int sumweight = 0;

            for(char ch : word.toCharArray()){
                sumweight += weights[ch - 'a'];
            }

            int value= sumweight % 26;

            result.append((char)('z' - value));
        }
        return result.toString();
    }
}