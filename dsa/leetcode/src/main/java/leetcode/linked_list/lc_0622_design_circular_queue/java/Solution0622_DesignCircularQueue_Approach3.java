package leetcode.linked_list.lc_0622_design_circular_queue.java;

// Problem: Design Circular Queue
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/design-circular-queue/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #622 - Design Circular Queue (Medium)
 *
 * Design your implementation of the circular queue. The circular queue is a linear data structure in which
 * the operations are performed based on FIFO (First In First Out) principle, and the last position is
 * connected back to the first position to make a circle. It is also called "Ring Buffer".
 *
 * One of the benefits of the circular queue is that we can make use of the spaces in front of the queue. In
 * a normal queue, once the queue becomes full, we cannot insert the next element even if there is a space
 * in front of the queue. But using the circular queue, we can use the space to store new values.
 *
 * Implement the MyCircularQueue class:
 *
 * - MyCircularQueue(k) Initializes the object with the size of the queue to be k.
 *
 * - int Front() Gets the front item from the queue. If the queue is empty, return -1.
 *
 * - int Rear() Gets the last item from the queue. If the queue is empty, return -1.
 *
 * - boolean enQueue(int value) Inserts an element into the circular queue. Return true if the operation is
 * successful.
 *
 * - boolean deQueue() Deletes an element from the circular queue. Return true if the operation is successful.
 *
 * - boolean isEmpty() Checks whether the circular queue is empty or not.
 *
 * - boolean isFull() Checks whether the circular queue is full or not.
 *
 * You must solve the problem without using the built-in queue data structure in your programming language.
 *
 * Example 1:
 *
 * Input
 * ["MyCircularQueue", "enQueue", "enQueue", "enQueue", "enQueue", "Rear", "isFull", "deQueue", "enQueue",
 * "Rear"]
 * [[3], [1], [2], [3], [4], [], [], [], [4], []]
 * Output
 * [null, true, true, true, false, 3, true, true, true, 4]
 *
 * Explanation
 * MyCircularQueue myCircularQueue = new MyCircularQueue(3);
 * myCircularQueue.enQueue(1); // return True
 * myCircularQueue.enQueue(2); // return True
 * myCircularQueue.enQueue(3); // return True
 * myCircularQueue.enQueue(4); // return False
 * myCircularQueue.Rear();     // return 3
 * myCircularQueue.isFull();   // return True
 * myCircularQueue.deQueue();  // return True
 * myCircularQueue.enQueue(4); // return True
 * myCircularQueue.Rear();     // return 4
 *
 * Constraints:
 *
 * - 1 <= k <= 1000
 *
 * - 0 <= value <= 1000
 *
 * - At most 3000 calls will be made to enQueue, deQueue, Front, Rear, isEmpty, and isFull.
 */
public class Solution0622_DesignCircularQueue_Approach3 {
    class MyCircularQueue {
        Node head=null;
        Node tail=null;
    
        int currentLength=0;
        int totalLength=0;
        public MyCircularQueue(int k) {
            head=new Node(-1);
            tail=new Node(-1);
    
            head.next=tail;
            head.prev=tail;
    
            tail.next=head;
            tail.prev =head;
    
            totalLength=k;
        }
        
        public boolean enQueue(int value) {
            if(isFull()){
                return false;
            }
    
            Node left = head.prev;
            Node right= head;
    
            Node temp = new Node(value);
    
            temp.next= right;
    
            right.prev = temp;
    
            left.next=temp;
    
            temp.prev=left;
    
            currentLength++;
    
            
    
            return true;
        }
        
        public boolean deQueue() {
            if(isEmpty()){
                return false;
            }
    
            Node left = tail;
            Node right= tail.next.next;
     
           left.next = right;
    
           right.prev = left;
    
    
            currentLength--;
    
            return true;
        }
        
        public int Front() {
            if(currentLength<=0){
                return -1;
            }
    
            return tail.next.val;
        }
        
        public int Rear() {
            if(currentLength<=0){
                return -1;
            }
    
            return head.prev.val;
        }
        
        public boolean isEmpty() {
            return currentLength==0 ? true : false;
        }
        
        public boolean isFull() {
            return currentLength==totalLength ? true : false;
        }
    
    }
    
    class Node{
        int val;
        Node next=null;
        Node prev=null;
    
        Node(int val){
            this.val=val;
        }
    }
}
