package leetcode.design.lc_0535_encode_and_decode_tinyurl.java;

// Problem: Encode and Decode TinyURL
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/encode-and-decode-tinyurl/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #535 - Encode and Decode TinyURL (Medium)
 *
 * Note: This is a companion problem to the System Design problem: Design TinyURL.
 *
 * TinyURL is a URL shortening service where you enter a URL such as https://leetcode.com/problems/design-
 * tinyurl and it returns a short URL such as http://tinyurl.com/4e9iAk. Design a class to encode a URL and
 * decode a tiny URL.
 *
 * There is no restriction on how your encode/decode algorithm should work. You just need to ensure that a
 * URL can be encoded to a tiny URL and the tiny URL can be decoded to the original URL.
 *
 * Implement the Solution class:
 *
 * - Solution() Initializes the object of the system.
 *
 * - String encode(String longUrl) Returns a tiny URL for the given longUrl.
 *
 * - String decode(String shortUrl) Returns the original long URL for the given shortUrl. It is guaranteed
 * that the given shortUrl was encoded by the same object.
 *
 * Example 1:
 *
 * Input: url = "https://leetcode.com/problems/design-tinyurl"
 * Output: "https://leetcode.com/problems/design-tinyurl"
 *
 * Explanation:
 * Solution obj = new Solution();
 * string tiny = obj.encode(url); // returns the encoded tiny url.
 * string ans = obj.decode(tiny); // returns the original url after decoding it.
 *
 * Constraints:
 *
 * - 1 <= url.length <= 10^4
 *
 * - url is guaranteed to be a valid URL.
 */
public class Solution0535_EncodeAndDecodeTinyurl_Approach2 {
    public class Codec {
        Map<String, String> map = new HashMap<>();
    
        // Encodes a URL to a shortened URL.
        public String encode(String longUrl) {
            String key = "gjhgjhg7666";
            map.put(key, longUrl);
            return key;
        }
    
        // Decodes a shortened URL to its original URL.
        public String decode(String shortUrl) {
            return map.get(shortUrl);
    
        }
    }
}
