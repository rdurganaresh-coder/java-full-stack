package leetcode.strings.lc_0811_subdomain_visit_count.java;

// Problem: Subdomain Visit Count
// Approach 2/2: Pummy- Efficient Code and Easy for a medium level . Not  94.57%
// Source: https://leetcode.com/problems/subdomain-visit-count/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #811 - Subdomain Visit Count (Medium)
 *
 * A website domain "discuss.leetcode.com" consists of various subdomains. At the top level, we have "com",
 * at the next level, we have "leetcode.com" and at the lowest level, "discuss.leetcode.com". When we visit
 * a domain like "discuss.leetcode.com", we will also visit the parent domains "leetcode.com" and "com"
 * implicitly.
 *
 * A count-paired domain is a domain that has one of the two formats "rep d1.d2.d3" or "rep d1.d2" where rep
 * is the number of visits to the domain and d1.d2.d3 is the domain itself.
 *
 * - For example, "9001 discuss.leetcode.com" is a count-paired domain that indicates that
 * discuss.leetcode.com was visited 9001 times.
 *
 * Given an array of count-paired domains cpdomains, return an array of the count-paired domains of each
 * subdomain in the input. You may return the answer in any order.
 *
 * Example 1:
 *
 * Input: cpdomains = ["9001 discuss.leetcode.com"]
 * Output: ["9001 leetcode.com","9001 discuss.leetcode.com","9001 com"]
 * Explanation: We only have one website domain: "discuss.leetcode.com".
 * As discussed above, the subdomain "leetcode.com" and "com" will also be visited. So they will all be
 * visited 9001 times.
 *
 * Example 2:
 *
 * Input: cpdomains = ["900 google.mail.com", "50 yahoo.com", "1 intel.mail.com", "5 wiki.org"]
 * Output: ["901 mail.com","50 yahoo.com","900 google.mail.com","5 wiki.org","5 org","1 intel.mail.com","951
 * com"]
 * Explanation: We will visit "google.mail.com" 900 times, "yahoo.com" 50 times, "intel.mail.com" once and
 * "wiki.org" 5 times.
 * For the subdomains, we will visit "mail.com" 900 + 1 = 901 times, "com" 900 + 50 + 1 = 951 times, and
 * "org" 5 times.
 *
 * Constraints:
 *
 * - 1 <= cpdomain.length <= 100
 *
 * - 1 <= cpdomain[i].length <= 100
 *
 * - cpdomain[i] follows either the "rep_i d1_i.d2_i.d3_i" format or the "rep_i d1_i.d2_i" format.
 *
 * - rep_i is an integer in the range [1, 10^4].
 *
 * - d1_i, d2_i, and d3_i consist of lowercase English letters.
 */
public class Solution0811_SubdomainVisitCount_Approach2 {
    public List<String> subdomainVisits(String[] cpdomains) {
        Map<String, Integer> map = new HashMap<>();

        for (String domainCount : cpdomains) {
            int spaceIndex = domainCount.indexOf(' ');
            int count = Integer.parseInt(domainCount.substring(0, spaceIndex));
            String domain = domainCount.substring(spaceIndex + 1);

            // Process each subdomain
            while (true) {
                map.merge(domain, count, Integer::sum);
                int dotIndex = domain.indexOf('.');
                if (dotIndex == -1) break;
                domain = domain.substring(dotIndex + 1);
            }
        }

        List<String> result = new ArrayList<>(map.size());
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            result.add(entry.getValue() + " " + entry.getKey());
        }

        return result;
    }
}
