package leetcode.strings.lc_1410_html_entity_parser.java;

// Problem: HTML Entity Parser
// Approach 1/1: Java Solution :)
// Source: https://leetcode.com/problems/html-entity-parser/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1410 - HTML Entity Parser (Medium)
 *
 * HTML entity parser is the parser that takes HTML code as input and replace all the entities of the
 * special characters by the characters itself.
 *
 * The special characters and their entities for HTML are:
 *
 * - Quotation Mark: the entity is &quot; and symbol character is ".
 *
 * - Single Quote Mark: the entity is &apos; and symbol character is '.
 *
 * - Ampersand: the entity is &amp; and symbol character is &.
 *
 * - Greater Than Sign: the entity is &gt; and symbol character is >.
 *
 * - Less Than Sign: the entity is &lt; and symbol character is <.
 *
 * - Slash: the entity is &frasl; and symbol character is /.
 *
 * Given the input text string to the HTML parser, you have to implement the entity parser.
 *
 * Return the text after replacing the entities by the special characters.
 *
 * Example 1:
 *
 * Input: text = "&amp; is an HTML entity but &ambassador; is not."
 * Output: "& is an HTML entity but &ambassador; is not."
 * Explanation: The parser will replace the &amp; entity by &
 *
 * Example 2:
 *
 * Input: text = "and I quote: &quot;...&quot;"
 * Output: "and I quote: \"...\""
 *
 * Constraints:
 *
 * - 1 <= text.length <= 10^5
 *
 * - The string may contain any possible characters out of all the 256 ASCII characters.
 */
public class Solution1410_HtmlEntityParser {
    public String entityParser(String text) {
        Map<String,String> map = new HashMap<>();
        map.put("&apos;","'");
        map.put("&quot;","\"");
        map.put("&gt;",">");
        map.put("&lt;","<");
        map.put("&frasl;","/");
        for(String key:map.keySet()){
            text = text.replaceAll(key,map.get(key));
        }
        text = text.replaceAll("&amp;","&");
        return text;
    }
}
