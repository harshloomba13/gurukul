/*
Word Break

Problem: Given a string s and a dictionary of strings wordDict, return true if s
can be segmented into a space-separated sequence of one or more dictionary words.

Note that the same word in the dictionary may be reused multiple times in the
segmentation.

Example:
Input:  s = "leetcode", wordDict = ["leet","code"]
Output: true
*/

import java.util.Arrays;
import java.util.List;

public class WordBreak {
    public static void main(String[] args) {
        String s = "leetcode";
        List<String> wordDict = Arrays.asList("leet", "code");
        System.out.println(wordBreak(s, wordDict));
    }

    static boolean wordBreak(String s, List<String> wordDict) {
        if(s.length() == 0) return true;
        for(int i =0;i<s.length();i++){

            String prefix = s.substring(0, i+1); 
            if(wordDict.contains(prefix)){
                String suffix = s.substring(i+1);
                if(wordBreak(suffix, wordDict)){
                    return true;
                }
            }
        }
        return false;
    }
}
