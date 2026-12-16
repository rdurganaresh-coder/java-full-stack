package leetcode.heaps.lc_0855_exam_room.java;

// Problem: Exam Room
// Approach 1/1: Java Simple Solution
// Source: https://leetcode.com/problems/exam-room/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #855 - Exam Room (Medium)
 *
 * There is an exam room with n seats in a single row labeled from 0 to n - 1.
 *
 * When a student enters the room, they must sit in the seat that maximizes the distance to the closest
 * person. If there are multiple such seats, they sit in the seat with the lowest number. If no one is in
 * the room, then the student sits at seat number 0.
 *
 * Design a class that simulates the mentioned exam room.
 *
 * Implement the ExamRoom class:
 *
 * - ExamRoom(int n) Initializes the object of the exam room with the number of the seats n.
 *
 * - int seat() Returns the label of the seat at which the next student will set.
 *
 * - void leave(int p) Indicates that the student sitting at seat p will leave the room. It is guaranteed
 * that there will be a student sitting at seat p.
 *
 * Example 1:
 *
 * Input
 * ["ExamRoom", "seat", "seat", "seat", "seat", "leave", "seat"]
 * [[10], [], [], [], [], [4], []]
 * Output
 * [null, 0, 9, 4, 2, null, 5]
 *
 * Explanation
 * ExamRoom examRoom = new ExamRoom(10);
 * examRoom.seat(); // return 0, no one is in the room, then the student sits at seat number 0.
 * examRoom.seat(); // return 9, the student sits at the last seat number 9.
 * examRoom.seat(); // return 4, the student sits at the last seat number 4.
 * examRoom.seat(); // return 2, the student sits at the last seat number 2.
 * examRoom.leave(4);
 * examRoom.seat(); // return 5, the student sits at the last seat number 5.
 *
 * Constraints:
 *
 * - 1 <= n <= 10^9
 *
 * - It is guaranteed that there is a student sitting at seat p.
 *
 * - At most 10^4 calls will be made to seat and leave.
 */
public class Solution0855_ExamRoom {
    class ExamRoom {
        TreeSet<int[]> intervals;
        TreeSet<Integer> pos;
        int n;
        public ExamRoom(int n) {
            intervals = new TreeSet<int[]>((a,b)->compare(a,b));
            pos = new TreeSet<>();
            pos.add(Integer.MIN_VALUE);
            pos.add(Integer.MAX_VALUE);
            intervals.add(new int[]{Integer.MIN_VALUE,Integer.MAX_VALUE});
            this.n = n;
        }
        int[] getInterval(int[]a){
            int low = Math.max(a[0],0);
            int high = Math.min(a[1],n-1);
            if(a[0]==Integer.MIN_VALUE || a[1]==Integer.MAX_VALUE){
                return new int[]{(high-low),low};
            }
            return new int[]{(high-low)/2,low};
        }
        int compare(int[]a, int b[]){
            int [] r1 = getInterval(a);
            int [] r2 = getInterval(b);
            if(r1[0]!=r2[0]){
                return r2[0] - r1[0];
            }
            return r1[1] - r2[1];
        }
        public int seat() {
            int [] interval = intervals.first();
            int seat = seatPos(interval);
            intervals.remove(interval);
            pos.add(seat);
            intervals.add(new int[]{interval[0],seat});
            intervals.add(new int[]{seat,interval[1]});
            return seat;
        }
        public void leave(int p) {
            int lower = pos.lower(p);
            int upper = pos.higher(p);
            pos.remove(p);
            intervals.remove(new int[]{lower,p});
            intervals.remove(new int[]{p,upper});
            intervals.add(new int[]{lower,upper});
        }
        int seatPos(int[]a){
            if(a[0]==Integer.MIN_VALUE){
                return 0;
            }
            if(a[1]==Integer.MAX_VALUE){
                return n-1;
            }
            return (a[0]+a[1])/2;
        }
    }
}
