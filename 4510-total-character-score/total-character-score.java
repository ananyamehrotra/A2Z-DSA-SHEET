class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] f=new int[256];
        for(char w:word.toCharArray()){
            f[w-'a']++;
        }
        int s=0;
        for(int i=0;i<chars.length();i++){
            char ch=chars.charAt(i);
            s+=Math.min(limits[i],f[ch-'a']);
        }
        return s;
    }
}