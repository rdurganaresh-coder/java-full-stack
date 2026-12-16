package leetcode.design.lc_0271_encode_and_decode_strings.java;

// Problem: Encode and Decode Strings
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/encode-and-decode-strings/

import java.util.*;

public class Solution0271_EncodeAndDecodeStrings {

    public String encode(List<String> strs) {
        StringBuilder encodedString = new StringBuilder();
        for (String str : strs) {
            encodedString.append(str.length()).append("#").append(str);
        }
        return encodedString.toString();
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int j = i;
            while (str.charAt(j) != '#') j++;

            int length = Integer.valueOf(str.substring(i, j));
            i = j + 1 + length;
            list.add(str.substring(j + 1, i));
        }
        return list;
    }
}
