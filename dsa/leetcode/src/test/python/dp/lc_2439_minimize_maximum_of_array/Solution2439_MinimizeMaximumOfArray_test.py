import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2439_minimize_maximum_of_array/python'))

import pytest

from Solution2439_MinimizeMaximumOfArray import Solution2439_MinimizeMaximumOfArray


def test_example1():
    assert Solution2439_MinimizeMaximumOfArray().minimizeArrayValue([3, 7, 1, 6]) == 5


def test_example2():
    assert Solution2439_MinimizeMaximumOfArray().minimizeArrayValue([10, 1]) == 10
