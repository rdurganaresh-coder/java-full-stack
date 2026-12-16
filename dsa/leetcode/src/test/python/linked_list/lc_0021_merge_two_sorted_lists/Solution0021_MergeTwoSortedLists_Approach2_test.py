import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/linked_list/lc_0021_merge_two_sorted_lists/python'))

import pytest

from Solution0021_MergeTwoSortedLists_Approach2 import Solution0021_MergeTwoSortedLists_Approach2


def test_example1():
    assert Solution0021_MergeTwoSortedLists_Approach2().mergeTwoLists([1, 2, 4], [1, 3, 4]) == [1, 1, 2, 3, 4, 4]


def test_example2():
    assert Solution0021_MergeTwoSortedLists_Approach2().mergeTwoLists([], []) == []


def test_example3():
    assert Solution0021_MergeTwoSortedLists_Approach2().mergeTwoLists([], [0]) == [0]
