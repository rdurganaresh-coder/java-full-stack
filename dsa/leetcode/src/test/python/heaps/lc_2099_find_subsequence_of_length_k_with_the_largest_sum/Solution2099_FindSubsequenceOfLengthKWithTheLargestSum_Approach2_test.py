import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2099_find_subsequence_of_length_k_with_the_largest_sum/python'))

import pytest

from Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach2 import Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach2


def test_example1():
    assert Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach2().maxSubsequence([2, 1, 3, 3], 2) == [3, 3]


def test_example2():
    assert Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach2().maxSubsequence([-1, -2, 3, 4], 3) == [-1, 3, 4]


def test_example3():
    assert Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach2().maxSubsequence([3, 4, 3, 3], 2) == [3, 4]
