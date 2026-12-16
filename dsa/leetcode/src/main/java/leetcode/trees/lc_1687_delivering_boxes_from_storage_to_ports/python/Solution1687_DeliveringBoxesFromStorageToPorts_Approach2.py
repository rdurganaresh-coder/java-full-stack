# Problem: Delivering Boxes from Storage to Ports
# Approach: [Python3] - O(N^2) -> O(N) Reduction
# Source: https://leetcode.com/problems/delivering-boxes-from-storage-to-ports/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque
class Solution1687_DeliveringBoxesFromStorageToPorts_Approach2:
    def boxDelivering(self, boxes: List[List[int]], portsCount: int, maxBoxes: int, maxWeight: int) -> int:
        if not boxes:
            return 0

        self.setup(boxes)
        N = len(boxes)
        # min_trips[i] = suppose you must handle boxes[i:] and you're at storage. what's the minimum cost needed
        # to go from storage, handle the rest of the boxes, and navigate back?
        min_trips = [0] * (N + 1)
        # left->right: indices in increasing order (push new indices at left), evict oldest indices from right
        # and satisfy trips_needed(i, j) + min_trips[j+1] to be increasing (so that oldest is minimal)
        avail_indices = deque()
        for i in range(N - 1, -1, -1):
            while avail_indices:
                # j in avail_indices means "navigate to i_port, port at index j inclusive => j - i_port + 1 inclusive"
                j = avail_indices[-1]
                if (
                    self.get_weight(i, j) > maxWeight or # total weight in the window above threshold
                    (j - i + 1 > maxBoxes) # too many boxes in window
                ):
                    avail_indices.pop()
                else:
                    break

            # ensure monotonic stack property
            # baseline: storage -> deliver box[i] -> back -> handle box[i+1:]
            baseline_cost = 2 + min_trips[i + 1]
            while avail_indices:
                j = avail_indices[0]
                t_needed = self.get_trips_needed(i, j)
                curr_cost = t_needed + min_trips[j + 1]
                if baseline_cost <= curr_cost:
                    # t_needed + min_trips[j + 1] will only increase from now => evict
                    avail_indices.popleft()
                else:
                    # larger, so property is ensured
                    break

            avail_indices.appendleft(i)
            best_i = avail_indices[-1]
            min_trips[i] = self.get_trips_needed(i, best_i) + min_trips[best_i + 1]

        return min_trips[0]

    def get_trips_needed(self, i, j):
        '''
        Suppose you are at storage and know in a cycle you travel to:
        storage -> port[i] -> port[i + 1] -> ... -> port[j - 1] -> port[j] -> storage.

        What is the total number of trips needed? Must be answerable in better than linear time.
        '''
        # assume you're at port[i] and start counting, do adjustment at end
        grp_i, grp_j = self._port_to_group[i], self._port_to_group[j]
        # the math is that if you transition between groups, which is just a subtraction
        # e.g grp 3 -> grp 5 means: grp 3 -> grp 4 -> grp 5
        cnt = grp_j - grp_i
        # +2 for to port[i] and port[j] to storage
        return 2 + cnt


    def get_weight(self, i, j):
        '''
        What is the total weight of all boxes from indices i to j inclusive?

        Need to answer in better than linear time
        '''
        res = self._pre_weights[j]
        if i > 0:
            res -= self._pre_weights[i - 1]

        return res

    def setup(self, box_infos):
        '''
        Preprocessing on box_infos s.t get_trips_needed and get_weight meet runtime requirements.
        '''
        N = len(box_infos)
        # trip counter can be done by mapping consecutive ports into a single group,
        # and then doing group arithmetic.
        # e.g [0-4]: 0; [5-7]: 1; [8-20]: 2. So if you request port 2 to port 6, then you start at group 0, transition to group 1 for a single trip.
        port_to_group = [0] * N
        curr_max_group = 0
        prev_port_val = box_infos[0][0]        
        # weight helper can be performed with prefix sums
        pre_weights = [0] * N
        pre_weights[0] = box_infos[0][1]
        for i, (port, wt) in enumerate(box_infos[1:], start = 1):
            # handle ports
            if port == prev_port_val:
                port_to_group[i] = curr_max_group
            else:
                curr_max_group += 1
                port_to_group[i] = curr_max_group
                prev_port_val = port

            # handle weights
            pre_weights[i] = pre_weights[i - 1] + wt

        self._pre_weights = pre_weights
        self._port_to_group = port_to_group
        return
