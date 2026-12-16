import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0035_search_insert_position/python'))

import pytest

from Solution0035_SearchInsertPosition_Approach1 import Solution0035_SearchInsertPosition_Approach1


def test_example1():
    assert Solution0035_SearchInsertPosition_Approach1().searchInsert([1, 3, 5, 6], 5) == 2


def test_example2():
    assert Solution0035_SearchInsertPosition_Approach1().searchInsert([1, 3, 5, 6], 2) == 1


def test_example3():
    assert Solution0035_SearchInsertPosition_Approach1().searchInsert([1, 3, 5, 6], 7) == 4
