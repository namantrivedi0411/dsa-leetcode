class Solution {
    private void findHappy(int n,List<String> happy,StringBuilder s,char[] c){
        if(s.length()==n){
            happy.add(s.toString());
            return;
        }
        for(char ch:c){
            if(s.length()>0 && s.charAt(s.length()-1)==ch){
                continue;
            }
            s.append(ch);
            findHappy(n,happy,s,c);
            s.deleteCharAt(s.length()-1);
        }
    }
    public String getHappyString(int n, int k) {
        List<String> happy=new ArrayList<>();
        StringBuilder s=new StringBuilder();
        char[] c={'a','b','c'};
        findHappy(n,happy,s,c);
        return k<=happy.size()?happy.get(k-1):"";
    }
}
