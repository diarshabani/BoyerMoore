import java.util.ArrayList;
import java.util.List;

public class BoyerMoore {

    private final String states;

    public BoyerMoore(String s) {
        //pattern matches should not be based off of character case sensitivity so defaulting to lower
        states=s.toLowerCase();
    }

    // Returns ALL starting indices where pattern p appears in the states string
    public List<Integer> findAllMatchesBadCharacter(String p) {
        //pattern matches should not be based off of character case sensitivity so defaulting to lower
        p=p.toLowerCase();
        List<Integer> matches = new ArrayList<>();

        // if pattern is null or length is 0 that means there is nothing to search for
        if (p == null || p.length() == 0) {
            return matches;
        }
        // if pattern exceeds the length of states we cannot make a match
        if (p.length() > states.length()) {
            return matches;
        }

        int[] last = buildBadCharTable(p); // build table based on the pattern

        int s_size = states.length();
        int p_size = p.length();

        // i = current alignment start in states
        for (int i = 0; i <= s_size - p_size; ) {

            int j = p_size - 1;
            // j = the current character we are checking inside the pattern.
            // We ALWAYS start from the *rightmost* character of the pattern because
            // the Boyer-Moore bad-character rule compares from right → left.

            // compare pattern from right to left
            for (; j >= 0 && p.charAt(j) == states.charAt(i + j); j--) {
                // This means p[j] matches the character in states at the aligned position i+j.
                // If it matches, we keep moving left (j--) to continue checking.
            }

            if (j < 0) {
                // full match found at alignment i
                matches.add(i);

                // shift pattern forward to continue searching for more matches
                // (simple non-overlapping shift by pattern length is fine for this assignment)
                i += p_size;
            } else {
                char badChar = states.charAt(i + j);
                // badChar = the character in states that caused the mismatch.
                // Example: at this alignment, p[j] != states[i+j], so THIS states[i+j] is the "bad character".
                // We now look up where (or if) this character appears in p to decide the shift.

                int lastPos = last[badChar];          // last occurrence of badChar in pattern, or -1
                int shift = Math.max(1, j - lastPos); // bad character rule shift

                i += shift;
                // We slide the entire pattern forward by "shift".
                // The shift is how far we can safely skip ahead while still possibly matching.
                // This avoids checking every position like a naive search.
            }
        }

        return matches;
    }

    // building table for bad character matching. We store the index of the last occurrence of a char,
    //size 128 as that should cover all the US states.
    public static int[] buildBadCharTable(String p){

        //intialize int array with value -1 indicating does not exist
        int[] last = new int[128];
        for(int i = 0; i < last.length; i++){
            last[i] = -1;
        }

        //update with index of char occurence
        // if a duplicate occurrence appears we do not update it as we are going from right to left in our search
        for(int i=p.length()-1; i>-1 ; i--){
            if(last[p.charAt(i)] == -1){
                last[p.charAt(i)]=i;
            }
        }
        return last;
    }
}
