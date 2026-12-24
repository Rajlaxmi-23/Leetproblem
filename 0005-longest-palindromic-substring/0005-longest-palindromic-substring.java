class Solution {
    public String longestPalindrome(String s) {
        int end=0;
        int start=0;

        for(int i=0 ; i<s.length();i++){
            int len1=expand(s,i,i);
            int len2=expand(s,i,i+1);

            int len=Math.max(len1,len2);// new palindrom string

            if(len > end-start + 1){ // check new palindrom with cur palindrom string
            start=i-(len-1)/2;
            end=i+len/2;

            }

        }
        return s.substring(start, end+1 );
        
    }
    public int expand(String s, int left,int right){
        while(left >= 0 && right < s.length() && s.charAt(left)== s.charAt(right)){
            // Because we are expanding the palindrome outward from its center.
            left--;
            right++;
        }
        return right-left-1;

    }
}