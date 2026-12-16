import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0873_length_of_longest_fibonacci_subsequence/python'))

import pytest

from Solution0873_LengthOfLongestFibonacciSubsequence_Approach3 import Solution0873_LengthOfLongestFibonacciSubsequence_Approach3


def test_example1():
    assert Solution0873_LengthOfLongestFibonacciSubsequence_Approach3().lenLongestFibSubseq([1, 2, 3, 4, 5, 6, 7, 8]) == 5


def test_example2():
    assert Solution0873_LengthOfLongestFibonacciSubsequence_Approach3().lenLongestFibSubseq([1, 3, 7, 11, 12, 14, 18]) == 3
