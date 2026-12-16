package leetcode.linked_list.lc_3510_minimum_pair_removal_to_sort_array_ii.java;

// Problem: Minimum Pair Removal to Sort Array II
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/minimum-pair-removal-to-sort-array-ii/

import java.util.*;

class Node {

    long value;
    int left;
    Node prev;
    Node next;

    Node(int value, int left) {
        this.value = value;
        this.left = left;
    }
}

class PQItem implements Comparable<PQItem> {

    Node first;
    Node second;
    long cost;

    PQItem(Node first, Node second, long cost) {
        this.first = first;
        this.second = second;
        this.cost = cost;
    }

    @Override
    public int compareTo(PQItem other) {
        if (this.cost == other.cost) {
            return this.first.left - other.first.left;
        }
        return this.cost < other.cost ? -1 : 1;
    }
}

/**
 * [PROBLEM STATEMENT]
 * #3510 - Minimum Pair Removal to Sort Array II (Hard)
 *
 * Given an array nums, you can perform the following operation any number of times:
 *
 * - Select the adjacent pair with the minimum sum in nums. If multiple such pairs exist, choose the
 * leftmost one.
 *
 * - Replace the pair with their sum.
 *
 * Return the minimum number of operations needed to make the array non-decreasing.
 *
 * An array is said to be non-decreasing if each element is greater than or equal to its previous element
 * (if it exists).
 *
 * Example 1:
 *
 * Input: nums = [5,2,3,1]
 *
 * Output: 2
 *
 * Explanation:
 *
 * - The pair (3,1) has the minimum sum of 4. After replacement, nums = [5,2,4].
 *
 * - The pair (2,4) has the minimum sum of 6. After replacement, nums = [5,6].
 *
 * The array nums became non-decreasing in two operations.
 *
 * Example 2:
 *
 * Input: nums = [1,2,2]
 *
 * Output: 0
 *
 * Explanation:
 *
 * The array nums is already sorted.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - -10^9 <= nums[i] <= 10^9
 */
public class Solution3510_MinimumPairRemovalToSortArrayIi_Approach1 {

    public int minimumPairRemoval(int[] nums) {
        PriorityQueue<PQItem> pq = new PriorityQueue<>();
        boolean[] merged = new boolean[nums.length];

        int decreaseCount = 0;
        int count = 0;
        Node head = new Node(nums[0], 0);
        Node current = head;

        for (int i = 1; i < nums.length; i++) {
            Node newNode = new Node(nums[i], i);
            current.next = newNode;
            newNode.prev = current;
            pq.offer(
                new PQItem(current, newNode, current.value + newNode.value)
            );
            if (nums[i - 1] > nums[i]) {
                decreaseCount++;
            }
            current = newNode;
        }

        while (decreaseCount > 0) {
            PQItem item = pq.poll();
            Node first = item.first;
            Node second = item.second;
            long cost = item.cost;

            if (
                merged[first.left] ||
                merged[second.left] ||
                first.value + second.value != cost
            ) {
                continue;
            }
            count++;
            if (first.value > second.value) {
                decreaseCount--;
            }

            Node prevNode = first.prev;
            Node nextNode = second.next;
            first.next = nextNode;
            if (nextNode != null) {
                nextNode.prev = first;
            }

            if (prevNode != null) {
                if (prevNode.value > first.value && prevNode.value <= cost) {
                    decreaseCount--;
                } else if (
                    prevNode.value <= first.value && prevNode.value > cost
                ) {
                    decreaseCount++;
                }

                pq.offer(new PQItem(prevNode, first, prevNode.value + cost));
            }

            if (nextNode != null) {
                if (second.value > nextNode.value && cost <= nextNode.value) {
                    decreaseCount--;
                } else if (
                    second.value <= nextNode.value && cost > nextNode.value
                ) {
                    decreaseCount++;
                }

                pq.offer(new PQItem(first, nextNode, cost + nextNode.value));
            }

            first.value = cost;
            merged[second.left] = true;
        }

        return count;
    }
}
