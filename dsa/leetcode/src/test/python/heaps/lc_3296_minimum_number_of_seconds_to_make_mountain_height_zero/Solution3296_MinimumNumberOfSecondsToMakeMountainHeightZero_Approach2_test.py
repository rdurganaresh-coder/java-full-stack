import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_3296_minimum_number_of_seconds_to_make_mountain_height_zero/python'))

import pytest

from Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach2 import Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach2


def test_example1():
    assert Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach2().minNumberOfSeconds(4, [2, 1, 1]) == 3


def test_example2():
    assert Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach2().minNumberOfSeconds(10, [3, 2, 2, 4]) == 12


def test_example3():
    assert Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach2().minNumberOfSeconds(5, [1]) == 15
