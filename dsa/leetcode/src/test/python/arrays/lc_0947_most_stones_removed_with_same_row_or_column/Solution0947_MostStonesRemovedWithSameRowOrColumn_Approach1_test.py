import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0947_most_stones_removed_with_same_row_or_column/python'))

import pytest

from Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach1 import Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach1


def test_example1():
    assert Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach1().removeStones([[0, 0], [0, 1], [1, 0], [1, 2], [2, 1], [2, 2]]) == 5


def test_example2():
    assert Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach1().removeStones([[0, 0], [0, 2], [1, 1], [2, 0], [2, 2]]) == 3


def test_example3():
    assert Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach1().removeStones([[0, 0]]) == 0
