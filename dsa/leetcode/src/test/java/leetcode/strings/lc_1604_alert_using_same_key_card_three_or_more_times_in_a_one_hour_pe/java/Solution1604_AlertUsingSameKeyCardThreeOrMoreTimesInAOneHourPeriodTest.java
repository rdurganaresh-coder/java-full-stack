package leetcode.strings.lc_1604_alert_using_same_key_card_three_or_more_times_in_a_one_hour_pe.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1604_AlertUsingSameKeyCardThreeOrMoreTimesInAOneHourPeriod}.
 * Problem: Alert Using Same Key-Card Three or More Times in a One Hour Period - https://leetcode.com/problems/alert-using-same-key-card-three-or-more-times-in-a-one-hour-period/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1604_AlertUsingSameKeyCardThreeOrMoreTimesInAOneHourPeriodTest {

    private final Solution1604_AlertUsingSameKeyCardThreeOrMoreTimesInAOneHourPeriod solution = new Solution1604_AlertUsingSameKeyCardThreeOrMoreTimesInAOneHourPeriod();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  keyName = ["daniel","daniel","daniel","luis","luis","luis","luis"], keyTime = ["10:00","10:40","11:00","09:00","11:00","13:00","15:00"]
        // Output: ["daniel"]
        String[] kn = new String[]{"daniel", "daniel", "daniel", "luis", "luis", "luis", "luis"};
        String[] kt = new String[]{"10:00", "10:40", "11:00", "09:00", "11:00", "13:00", "15:00"};
        List<String> expected = List.of("daniel");

        List<String> actual = solution.alertNames(kn, kt);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  keyName = ["alice","alice","alice","bob","bob","bob","bob"], keyTime = ["12:01","12:00","18:00","21:00","21:20","21:30","23:00"]
        // Output: ["bob"]
        String[] kn = new String[]{"alice", "alice", "alice", "bob", "bob", "bob", "bob"};
        String[] kt = new String[]{"12:01", "12:00", "18:00", "21:00", "21:20", "21:30", "23:00"};
        List<String> expected = List.of("bob");

        List<String> actual = solution.alertNames(kn, kt);

        assertEquals(expected, actual);
    }
}
