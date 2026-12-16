import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0674_longest_continuous_increasing_subsequence/python'))

import pytest

from Solution0674_LongestContinuousIncreasingSubsequence_Approach2 import Solution0674_LongestContinuousIncreasingSubsequence_Approach2


def test_example1():
    assert Solution0674_LongestContinuousIncreasingSubsequence_Approach2().findLengthOfLCIS([1, 3, 5, 4, 7]) == 3


def test_example2():
    assert Solution0674_LongestContinuousIncreasingSubsequence_Approach2().findLengthOfLCIS([2, 2, 2, 2, 2]) == 1
