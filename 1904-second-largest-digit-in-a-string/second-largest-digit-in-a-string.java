class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int secondLargest = -1;

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);

            if(Character.isDigit(ch)){
                int digits = ch -'0';

                if(digits > largest){
                    secondLargest = largest;
                    largest = digits;
                }else if(digits < largest && digits > secondLargest){
                    secondLargest = digits;
                }
            }
        }
        return secondLargest;
    }
}