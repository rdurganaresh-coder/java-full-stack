package leetcode.strings.lc_2446_determine_if_two_events_have_conflict.java;

// Problem: Determine if Two Events Have Conflict
// Approach 2/2: Simple Java ||5 ms
// Source: https://leetcode.com/problems/determine-if-two-events-have-conflict/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2446 - Determine if Two Events Have Conflict (Easy)
 *
 * You are given two arrays of strings that represent two inclusive events that happened on the same day,
 * event1 and event2, where:
 *
 * - event1 = [startTime_1, endTime_1] and
 *
 * - event2 = [startTime_2, endTime_2].
 *
 * Event times are valid 24 hours format in the form of HH:MM.
 *
 * A conflict happens when two events have some non-empty intersection (i.e., some moment is common to both
 * events).
 *
 * Return true if there is a conflict between two events. Otherwise, return false.
 *
 * Example 1:
 *
 * Input: event1 = ["01:15","02:00"], event2 = ["02:00","03:00"]
 * Output: true
 * Explanation: The two events intersect at time 2:00.
 *
 * Example 2:
 *
 * Input: event1 = ["01:00","02:00"], event2 = ["01:20","03:00"]
 * Output: true
 * Explanation: The two events intersect starting from 01:20 to 02:00.
 *
 * Example 3:
 *
 * Input: event1 = ["10:00","11:00"], event2 = ["14:00","15:00"]
 * Output: false
 * Explanation: The two events do not intersect.
 *
 * Constraints:
 *
 * - event1.length == event2.length == 2
 *
 * - event1[i].length == event2[i].length == 5
 *
 * - startTime_1 <= endTime_1
 *
 * - startTime_2 <= endTime_2
 *
 * - All the event times follow the HH:MM format.
 */
public class Solution2446_DetermineIfTwoEventsHaveConflict_Approach2 {
    public int f(String s){
        int res =0;
        res  = res + 60 *Integer.parseInt(s.substring(0,2));
        res+=Integer.parseInt(s.substring(3,5));
        return res;
    }
    public boolean haveConflict(String[] event1, String[] event2) {
        int e1Start = f(event1[0]); 
        int e1End = f(event1[1]); 
        int e2Start = f(event2[0]); 
        int e2End = f(event2[1]); 
        System.out.println(e1Start );
        System.out.println(e1End );
        System.out.println(e2Start );
        System.out.println(e2End );
        return e1Start <= e2End && e2Start <= e1End;
    }
}
