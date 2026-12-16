package leetcode.stacks_queues.lc_0735_asteroid_collision.java;

// Problem: Asteroid Collision
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/asteroid-collision/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #735 - Asteroid Collision (Medium)
 *
 * We are given an array asteroids of integers representing asteroids in a row. The indices of the asteroid
 * in the array represent their relative position in space.
 *
 * For each asteroid, the absolute value represents its size, and the sign represents its direction
 * (positive meaning right, negative meaning left). Each asteroid moves at the same speed.
 *
 * Find out the state of the asteroids after all collisions. If two asteroids meet, the smaller one will
 * explode. If both are the same size, both will explode. Two asteroids moving in the same direction will
 * never meet.
 *
 * Example 1:
 *
 * Input: asteroids = [5,10,-5]
 * Output: [5,10]
 * Explanation: The 10 and -5 collide resulting in 10. The 5 and 10 never collide.
 *
 * Example 2:
 *
 * Input: asteroids = [8,-8]
 * Output: []
 * Explanation: The 8 and -8 collide exploding each other.
 *
 * Example 3:
 *
 * Input: asteroids = [10,2,-5]
 * Output: [10]
 * Explanation: The 2 and -5 collide resulting in -5. The 10 and -5 collide resulting in 10.
 *
 * Example 4:
 *
 * Input: asteroids = [3,5,-6,2,-1,4]
 * Output: [-6,2,4]
 * Explanation: The asteroid -6 makes the asteroid 3 and 5 explode, and then continues going left. On the
 * other side, the asteroid 2 destroys -1. Since 2 and 4 are both moving right, they never collide.
 *
 * Constraints:
 *
 * - 2 <= asteroids.length <= 10^4
 *
 * - -1000 <= asteroids[i] <= 1000
 *
 * - asteroids[i] != 0
 */
public class Solution0735_AsteroidCollision_Approach2 {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        int index = 0;
        
        while(index < asteroids.length) {
            int a = asteroids[index];
            if(stack.isEmpty()) {
                stack.push(a);
                index++;
            } else {
                if(stack.peek() > 0 && a < 0) {
                    if(Math.abs(stack.peek()) > Math.abs(a)) {
                        index++;
                    } else if(Math.abs(stack.peek()) < Math.abs(a)) {
                        stack.pop();
                    } else {
                        index++;
                        stack.pop();
                    }
                } else {
                    stack.push(a);
                    index++;
                }
            }
        }
        
        int[] res = new int[stack.size()];
        for(int i=res.length-1; i>=0 ;i--) {
            res[i] = stack.pop();
        }
        return res;
    }
}
