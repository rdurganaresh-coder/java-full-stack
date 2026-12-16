# Problem: Statistics from a Large Sample
# Approach: Easiest Solution . seperate function for finding median
# Source: https://leetcode.com/problems/statistics-from-a-large-sample/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1093_StatisticsFromALargeSample_Approach1:
    def sampleStats(self, count: List[int]) -> List[float]:
        minimum=float('inf')
        maximum=float('-inf')
        mode=0
        frequency=0
        total=0
        samples=sum(count)
        for i,val in enumerate(count): #i is number and val is it's freqency
            if val!=0: #if number present in sample choose minimum and maximum
                minimum=min(minimum,i)
                maximum=max(maximum,i)
                if val>frequency: #if frequency of current number is larger then set mode as i
                    mode=i
                    frequency=val
                total+=i*val  #compute total sum 
        mean=total/samples #compute mean

        def median_search(median):
            for i,val in enumerate(count):
                if val!=0:
                    median-=val
                if median<=0:
                    return i
                    break
        if samples%2==1: #if odd number of sample only one median 
            median=median_search(samples//2 +1)
        else:
            median=(median_search(samples//2) + median_search(samples//2 + 1))/2 #if even samples then take avgrage of two median
        return [minimum,maximum,mean,median,mode]
