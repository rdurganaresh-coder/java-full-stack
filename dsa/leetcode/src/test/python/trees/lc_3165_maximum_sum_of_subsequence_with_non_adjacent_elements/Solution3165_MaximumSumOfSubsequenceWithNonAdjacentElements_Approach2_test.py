import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3165_maximum_sum_of_subsequence_with_non_adjacent_elements/python'))

import pytest

from Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements_Approach2 import Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements_Approach2


def test_example1():
    assert Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements_Approach2().maximumSumSubsequence([3, 5, 9], [[1, -2], [0, -3]]) == 21


def test_example2():
    assert Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements_Approach2().maximumSumSubsequence([0, -1], [[0, -5]]) == 0
