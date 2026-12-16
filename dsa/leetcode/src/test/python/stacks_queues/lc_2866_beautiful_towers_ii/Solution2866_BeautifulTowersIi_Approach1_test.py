import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_2866_beautiful_towers_ii/python'))

import pytest

from Solution2866_BeautifulTowersIi_Approach1 import Solution2866_BeautifulTowersIi_Approach1


def test_example1():
    assert Solution2866_BeautifulTowersIi_Approach1().maximumSumOfHeights([5, 3, 4, 1, 1]) == 13


def test_example2():
    assert Solution2866_BeautifulTowersIi_Approach1().maximumSumOfHeights([6, 5, 3, 9, 2, 7]) == 22


def test_example3():
    assert Solution2866_BeautifulTowersIi_Approach1().maximumSumOfHeights([3, 2, 5, 5, 2, 3]) == 18
