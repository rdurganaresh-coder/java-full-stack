import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2501_longest_square_streak_in_an_array/python'))

import pytest

from Solution2501_LongestSquareStreakInAnArray_Approach3 import Solution2501_LongestSquareStreakInAnArray_Approach3


def test_example1():
    assert Solution2501_LongestSquareStreakInAnArray_Approach3().longestSquareStreak([4, 3, 6, 16, 8, 2]) == 3


def test_example2():
    assert Solution2501_LongestSquareStreakInAnArray_Approach3().longestSquareStreak([2, 3, 5, 6, 7]) == -1
