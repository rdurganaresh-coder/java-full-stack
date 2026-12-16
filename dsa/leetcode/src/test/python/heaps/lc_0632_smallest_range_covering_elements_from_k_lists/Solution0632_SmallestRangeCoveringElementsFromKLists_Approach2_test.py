import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_0632_smallest_range_covering_elements_from_k_lists/python'))

import pytest

from Solution0632_SmallestRangeCoveringElementsFromKLists_Approach2 import Solution0632_SmallestRangeCoveringElementsFromKLists_Approach2


def test_example1():
    assert Solution0632_SmallestRangeCoveringElementsFromKLists_Approach2().smallestRange([[4, 10, 15, 24, 26], [0, 9, 12, 20], [5, 18, 22, 30]]) == [20, 24]


def test_example2():
    assert Solution0632_SmallestRangeCoveringElementsFromKLists_Approach2().smallestRange([[1, 2, 3], [1, 2, 3], [1, 2, 3]]) == [1, 1]
