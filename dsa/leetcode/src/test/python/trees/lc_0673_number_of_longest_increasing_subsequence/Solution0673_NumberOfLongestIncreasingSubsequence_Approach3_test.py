import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0673_number_of_longest_increasing_subsequence/python'))

import pytest

from Solution0673_NumberOfLongestIncreasingSubsequence_Approach3 import Solution0673_NumberOfLongestIncreasingSubsequence_Approach3


def test_example1():
    assert Solution0673_NumberOfLongestIncreasingSubsequence_Approach3().findNumberOfLIS([1, 3, 5, 4, 7]) == 2


def test_example2():
    assert Solution0673_NumberOfLongestIncreasingSubsequence_Approach3().findNumberOfLIS([2, 2, 2, 2, 2]) == 5
