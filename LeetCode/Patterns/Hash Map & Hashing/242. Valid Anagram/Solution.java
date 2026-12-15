class Solution {
    public boolean isAnagram(String s, String t) {
        char chs[]=s.toCharArray();
        char cht[]=t.toCharArray();
        Arrays.sort(chs);
        Arrays.sort(cht);
        s="";t="";
        for(char c:chs){
            s+=c;
        }
        for(char c:cht){
            t+=c;
        }
        if(s.equals(t)){
            return true;
        }else{
            return false;
        }
    }
}