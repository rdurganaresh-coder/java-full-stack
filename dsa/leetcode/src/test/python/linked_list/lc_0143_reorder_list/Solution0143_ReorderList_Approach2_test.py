import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/linked_list/lc_0143_reorder_list/python'))

import pytest

from Solution0143_ReorderList_Approach2 import Solution0143_ReorderList_Approach2


def test_example1():
    assert Solution0143_ReorderList_Approach2().reorderList([1, 2, 3, 4]) == [1, 4, 2, 3]


def test_example2():
    assert Solution0143_ReorderList_Approach2().reorderList([1, 2, 3, 4, 5]) == [1, 5, 2, 4, 3]
