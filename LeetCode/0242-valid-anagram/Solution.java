class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        char[] num1 = s.toCharArray();
        char[] num2 = t.toCharArray();
        Arrays.sort(num1);
        Arrays.sort(num2);
        if(Arrays.equals(num1,num2)){
            return true;
        }
        else{
            return false;
        }
    }
}