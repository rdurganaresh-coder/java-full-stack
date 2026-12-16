package leetcode.trees.lc_0731_my_calendar_ii.java;

// Problem: My Calendar II
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/my-calendar-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #731 - My Calendar II (Medium)
 *
 * You are implementing a program to use as your calendar. We can add a new event if adding the event will
 * not cause a triple booking.
 *
 * A triple booking happens when three events have some non-empty intersection (i.e., some moment is common
 * to all the three events.).
 *
 * The event can be represented as a pair of integers startTime and endTime that represents a booking on the
 * half-open interval [startTime, endTime), the range of real numbers x such that startTime <= x < endTime.
 *
 * Implement the MyCalendarTwo class:
 *
 * - MyCalendarTwo() Initializes the calendar object.
 *
 * - boolean book(int startTime, int endTime) Returns true if the event can be added to the calendar
 * successfully without causing a triple booking. Otherwise, return false and do not add the event to the
 * calendar.
 *
 * Example 1:
 *
 * Input
 * ["MyCalendarTwo", "book", "book", "book", "book", "book", "book"]
 * [[], [10, 20], [50, 60], [10, 40], [5, 15], [5, 10], [25, 55]]
 * Output
 * [null, true, true, true, false, true, true]
 *
 * Explanation
 * MyCalendarTwo myCalendarTwo = new MyCalendarTwo();
 * myCalendarTwo.book(10, 20); // return True, The event can be booked.
 * myCalendarTwo.book(50, 60); // return True, The event can be booked.
 * myCalendarTwo.book(10, 40); // return True, The event can be double booked.
 * myCalendarTwo.book(5, 15);  // return False, The event cannot be booked, because it would result in a
 * triple booking.
 * myCalendarTwo.book(5, 10); // return True, The event can be booked, as it does not use time 10 which is
 * already double booked.
 * myCalendarTwo.book(25, 55); // return True, The event can be booked, as the time in [25, 40) will be
 * double booked with the third event, the time [40, 50) will be single booked, and the time [50, 55) will
 * be double booked with the second event.
 *
 * Constraints:
 *
 * - 0 <= start < end <= 10^9
 *
 * - At most 1000 calls will be made to book.
 */
public class Solution0731_MyCalendarIi_Approach2 {
    class MyCalendarTwo {
    
        private TreeMap<Integer, Integer> bookingCount;
        private int maxOverlappedBooking;
    
        public MyCalendarTwo() {
            bookingCount = new TreeMap<>();
            maxOverlappedBooking = 2;
        }
    
        public boolean book(int start, int end) {
            // Increase the booking count at 'start' and decrease at 'end'.
            bookingCount.put(start, bookingCount.getOrDefault(start, 0) + 1);
            bookingCount.put(end, bookingCount.getOrDefault(end, 0) - 1);
    
            int overlappedBooking = 0;
    
            // Calculate the prefix sum of bookings.
            for (Map.Entry<Integer, Integer> entry : bookingCount.entrySet()) {
                overlappedBooking += entry.getValue();
    
                // If the number of overlaps exceeds the allowed limit, rollback and
                // return false.
                if (overlappedBooking > maxOverlappedBooking) {
                    // Rollback changes.
                    bookingCount.put(start, bookingCount.get(start) - 1);
                    bookingCount.put(end, bookingCount.get(end) + 1);
    
                    // Clean up if the count becomes zero to maintain the map clean.
                    if (bookingCount.get(start) == 0) {
                        bookingCount.remove(start);
                    }
    
                    return false;
                }
            }
    
            return true;
        }
    }
}
