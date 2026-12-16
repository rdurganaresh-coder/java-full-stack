package leetcode.dp.lc_1125_smallest_sufficient_team.java;

// Problem: Smallest Sufficient Team
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/smallest-sufficient-team/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1125 - Smallest Sufficient Team (Hard)
 *
 * In a project, you have a list of required skills req_skills, and a list of people. The i^th person
 * people[i] contains a list of skills that the person has.
 *
 * Consider a sufficient team: a set of people such that for every required skill in req_skills, there is at
 * least one person in the team who has that skill. We can represent these teams by the index of each
 * person.
 *
 * - For example, team = [0, 1, 3] represents the people with skills people[0], people[1], and people[3].
 *
 * Return any sufficient team of the smallest possible size, represented by the index of each person. You
 * may return the answer in any order.
 *
 * It is guaranteed an answer exists.
 *
 * Example 1:
 *
 * Input: req_skills = ["java","nodejs","reactjs"], people = [["java"],["nodejs"],["nodejs","reactjs"]]
 * Output: [0,2]
 *
 * Example 2:
 *
 * Input: req_skills = ["algorithms","math","java","reactjs","csharp","aws"], people = [["algorithms","math"
 * ,"java"],["algorithms","math","reactjs"],["java","csharp","aws"],["reactjs","csharp"],["csharp","math"],[
 * "aws","java"]]
 * Output: [1,2]
 *
 * Constraints:
 *
 * - 1 <= req_skills.length <= 16
 *
 * - 1 <= req_skills[i].length <= 16
 *
 * - req_skills[i] consists of lowercase English letters.
 *
 * - All the strings of req_skills are unique.
 *
 * - 1 <= people.length <= 60
 *
 * - 0 <= people[i].length <= 16
 *
 * - 1 <= people[i][j].length <= 16
 *
 * - people[i][j] consists of lowercase English letters.
 *
 * - All the strings of people[i] are unique.
 *
 * - Every skill in people[i] is a skill in req_skills.
 *
 * - It is guaranteed a sufficient team exists.
 */
public class Solution1125_SmallestSufficientTeam_Approach2 {
    int n;
    int skillsMaskOfPerson[];
    long dp[];
    private Long f(int skillsMask) {
        if (skillsMask == 0) {
            return 0L;
        }
        if (dp[skillsMask] != -1) {
            return dp[skillsMask];
        }
        for (int i = 0; i < n; i++) {
            int smallerSkillsMask = skillsMask & ~skillsMaskOfPerson[i];
            if (smallerSkillsMask != skillsMask) {
                long peopleMask = f(smallerSkillsMask) | (1L << i);
                if (dp[skillsMask] == -1 || Long.bitCount(peopleMask) <
                                                Long.bitCount(dp[skillsMask])) {
                    dp[skillsMask] = peopleMask;
                }
            }
        }
        return dp[skillsMask];
    }
    public int[] smallestSufficientTeam(String[] req_skills, List<List<String>> people) {
        n = people.size();
        int m = req_skills.length;
        HashMap<String, Integer> skillId = new HashMap<String, Integer>();
        for (int i = 0; i < m; i++) {
            skillId.put(req_skills[i], i);
        }
        skillsMaskOfPerson = new int[n];
        for (int i = 0; i < n; i++) {
            for (String skill : people.get(i)) {
                skillsMaskOfPerson[i] |= 1 << skillId.get(skill);
            }
        }
        dp = new long [1 << m];
        Arrays.fill(dp, -1);
        long answerMask = f((1 << m) - 1);
        int ans[] = new int [Long.bitCount(answerMask)];
        int ptr = 0;
        for (int i = 0; i < n; i++) {
            if (((answerMask >> i) & 1) == 1) {
                ans[ptr++] = i;
            }
        }
        return ans;
    }
}
