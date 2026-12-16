import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_1203_sort_items_by_groups_respecting_dependencies/python'))

import pytest

from Solution1203_SortItemsByGroupsRespectingDependencies_Approach1 import Solution1203_SortItemsByGroupsRespectingDependencies_Approach1


def test_example1():
    assert Solution1203_SortItemsByGroupsRespectingDependencies_Approach1().sortItems(8, 2, [-1, -1, 1, 0, 0, 1, 0, -1], [[], [6], [5], [6], [3, 6], [], [], []]) == [6, 3, 4, 1, 5, 2, 0, 7]


def test_example2():
    assert Solution1203_SortItemsByGroupsRespectingDependencies_Approach1().sortItems(8, 2, [-1, -1, 1, 0, 0, 1, 0, -1], [[], [6], [5], [6], [3], [], [4], []]) == []
