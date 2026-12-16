import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1578_minimum_time_to_make_rope_colorful/python'))

import pytest

from Solution1578_MinimumTimeToMakeRopeColorful import Solution1578_MinimumTimeToMakeRopeColorful


def test_example1():
    assert Solution1578_MinimumTimeToMakeRopeColorful().minCost('abaac', [1, 2, 3, 4, 5]) == 3


def test_example2():
    assert Solution1578_MinimumTimeToMakeRopeColorful().minCost('abc', [1, 2, 3]) == 0


def test_example3():
    assert Solution1578_MinimumTimeToMakeRopeColorful().minCost('aabaa', [1, 2, 3, 4, 1]) == 2
