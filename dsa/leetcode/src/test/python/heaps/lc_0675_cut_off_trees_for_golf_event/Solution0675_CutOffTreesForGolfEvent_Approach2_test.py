import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_0675_cut_off_trees_for_golf_event/python'))

import pytest

from Solution0675_CutOffTreesForGolfEvent_Approach2 import Solution0675_CutOffTreesForGolfEvent_Approach2


def test_example1():
    assert Solution0675_CutOffTreesForGolfEvent_Approach2().cutOffTree([[1, 2, 3], [0, 0, 4], [7, 6, 5]]) == 6


def test_example2():
    assert Solution0675_CutOffTreesForGolfEvent_Approach2().cutOffTree([[1, 2, 3], [0, 0, 0], [7, 6, 5]]) == -1


def test_example3():
    assert Solution0675_CutOffTreesForGolfEvent_Approach2().cutOffTree([[2, 3, 4], [0, 0, 5], [8, 7, 6]]) == 6
