import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_2865_beautiful_towers_i/python'))

import pytest

from Solution2865_BeautifulTowersI import Solution2865_BeautifulTowersI


def test_example1():
    assert Solution2865_BeautifulTowersI().maximumSumOfHeights([5, 3, 4, 1, 1]) == 13


def test_example2():
    assert Solution2865_BeautifulTowersI().maximumSumOfHeights([6, 5, 3, 9, 2, 7]) == 22


def test_example3():
    assert Solution2865_BeautifulTowersI().maximumSumOfHeights([3, 2, 5, 5, 2, 3]) == 18
