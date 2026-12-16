import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0830_positions_of_large_groups/python'))

import pytest

from Solution0830_PositionsOfLargeGroups_Approach1 import Solution0830_PositionsOfLargeGroups_Approach1


def test_example1():
    assert Solution0830_PositionsOfLargeGroups_Approach1().largeGroupPositions('abbxxxxzzy') == [[3, 6]]


def test_example2():
    assert Solution0830_PositionsOfLargeGroups_Approach1().largeGroupPositions('abc') == []


def test_example3():
    assert Solution0830_PositionsOfLargeGroups_Approach1().largeGroupPositions('abcdddeeeeaabbbcd') == [[3, 5], [6, 9], [12, 14]]
