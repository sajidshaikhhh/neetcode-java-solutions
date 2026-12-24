class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] answers = new int[temperatures.length];
        answers[temperatures.length-1] =0 ;
        for(int i=0;i<temperatures.length-1;i++){
            for(int j= i+1;j<temperatures.length;j++){
                if(temperatures[j] > temperatures[i]){
                    answers[i] = j-i;
                    break;
                }
            }
        }
        return answers;
    }
}
