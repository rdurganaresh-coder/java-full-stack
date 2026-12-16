import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1855_maximum_distance_between_a_pair_of_values/python'))

import pytest

from Solution1855_MaximumDistanceBetweenAPairOfValues_Approach2 import Solution1855_MaximumDistanceBetweenAPairOfValues_Approach2


def test_example1():
    assert Solution1855_MaximumDistanceBetweenAPairOfValues_Approach2().maxDistance([55, 30, 5, 4, 2], [100, 20, 10, 10, 5]) == 2


def test_example2():
    assert Solution1855_MaximumDistanceBetweenAPairOfValues_Approach2().maxDistance([2, 2, 2], [10, 10, 1]) == 1


def test_example3():
    assert Solution1855_MaximumDistanceBetweenAPairOfValues_Approach2().maxDistance([30, 29, 19, 5], [25, 25, 25, 25, 25]) == 2
