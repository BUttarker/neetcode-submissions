//count chars and see if each one has the same amount of same chars. 
// check the length of both strings are the same. 
// turn the string into an array. 
//sort them
//see if the contents of the arrays are equal.
class Solution {
    public boolean isAnagram(String s, String t) {
        //first check that the lenght of the strings are not the same. if not the same, return false. 
        if (s.length() != t.length()) {
            return false;
        }

        //turn both strings into arrays so it is easier to use.
        char[] sArray = s.toCharArray();
        char[] tArray = t.toCharArray();

        //sort
        Arrays.sort(sArray);
        Arrays.sort(tArray);

        //check if the contents of the array are the same. 
        if (Arrays.equals(sArray, tArray)) {
            return true;
        }

        //else
        return false;
    }
}
