# Problem: Maximum Product of the Length of Two Palindromic Substrings
# Approach: MANACHER +Prefix+ Suffix +TWEAKS + HARDEST Q on planet 
# Source: https://leetcode.com/problems/maximum-product-of-the-length-of-two-palindromic-substrings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach3:
    def maxProduct(self, s: str) -> int:
        #MANACHER O(n)---------------------------------------------------------------------------------------------------------------------

        #transforing the string s adddding # in it to make it of odd legnth
        t = '#'+ "#".join(s) +'#' #t is the transformed string with hastags
        n = len(t)

        P = [0]*n  #to store the palindromic shits
        #one thing to not that at even values it will be sotring the palindromic radiuses of hashtags which we don care about

        #BOX variables_________________________
        center = 0     #Index of center of box 
        right  = 0     #Right boundary of box 

        max_len = 0      #Max band in room length till now 
        max_center = 0   #It's index

        #MAIN LOOP___________________________________________________________________________________________________

        for i in range(n):

            mirror = 2*center-i

            if i<right: 
                #reuse then
                P[i]= min(P[mirror], (right-i))


            #EXPAND IN ALL CASE 
            l = i - (P[i]+1) 
            r = i + (P[i]+1)
            while l>=0 and r<n and t[l]==t[r]:
                P[i]+=1
                l-=1#--
                r+=1#++


            #Update the box 
            if right< i+P[i] : #Update the box center and boundary. 
                right = i+P[i]
                center = i 


            #update answer variable
            if max_len < P[i]: #Update the box center and boundary. 
                max_len = P[i]
                max_center = i
        #-----------------------------------------------------------------------------------
        #FOUND OUT LPS
        # HastaggedLPS = t[ max_center - max_len : max_center+max_len+1 ]

        # cleanLPS = HastaggedLPS.replace('#', "")

        # len_LPS = len(cleanLPS)
        #-----------------------------------------------------------------------------------
    #========================================================================================================================



        # P array is already filled  by above code

        #Note that for the filled p array,at all the even indices filled in the p array 
        #denotes the radius of the hashtag characters only, so we don't need them.
        # We only care about the odd positions. 

        # t = "#z#a#a#a#x#b#b#b#y#"
        # s = "zaaaxbbby"
        Pclean = []
        for i in range(n):
            if i%2==1:
                Pclean.append((P[i]+1)//2)
        #print(Pclean) #[1, 1, 2, 1, 1, 1, 2, 1, 1]
        #index.          0  1  2  3  4  5  6  7  8
        N = len(Pclean)


#PREFIXARR===========================================================
        prefix = [0]*N

        for i in range(N):
            radius = Pclean[i]
            length = 2*radius - 1
            end = i + radius - 1
            if end < N:
                prefix[end] = max(prefix[end], length)

        # Shrink RIGHT-TO-LEFT: palindrome of len L ending at i+1
        # => sub-palindrome of len L-2 ending at i
        for i in range(N-2, -1, -1):
            prefix[i] = max(prefix[i], prefix[i+1] - 2)

        # Carry forward the best seen so far
        for i in range(1, N):
            prefix[i] = max(prefix[i], prefix[i-1])


    #SUFFIX===========================================================
        suffix = [0]*N

        for i in range(N):
            radius = Pclean[i]
            length = 2*radius - 1
            start = i - radius + 1
            if 0 <= start < N:
                suffix[start] = max(suffix[start], length)

        # Shrink LEFT-TO-RIGHT: palindrome of len L starting at i-1
        # => sub-palindrome of len L-2 starting at i
        for i in range(1, N):
            suffix[i] = max(suffix[i], suffix[i-1] - 2)

        # Carry backward the best seen so far
        for i in range(N-2, -1, -1):
            suffix[i] = max(suffix[i], suffix[i+1])


    #ANSWER===========================================================
        ans = 0
        for i in range(N-1):
            ans = max(ans, prefix[i] * suffix[i+1])

        return ans
#============================================================================================================================================
