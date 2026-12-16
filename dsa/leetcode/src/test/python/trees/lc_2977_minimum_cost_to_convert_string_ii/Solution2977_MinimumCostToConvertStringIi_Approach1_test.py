import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2977_minimum_cost_to_convert_string_ii/python'))

import pytest

from Solution2977_MinimumCostToConvertStringIi_Approach1 import Solution2977_MinimumCostToConvertStringIi_Approach1


def test_example1():
    assert Solution2977_MinimumCostToConvertStringIi_Approach1().minimumCost('abcd', 'acbe', ['a', 'b', 'c', 'c', 'e', 'd'], ['b', 'c', 'b', 'e', 'b', 'e'], [2, 5, 5, 1, 2, 20]) == 28


def test_example2():
    assert Solution2977_MinimumCostToConvertStringIi_Approach1().minimumCost('abcdefgh', 'acdeeghh', ['bcd', 'fgh', 'thh'], ['cde', 'thh', 'ghh'], [1, 3, 5]) == 9


def test_example3():
    assert Solution2977_MinimumCostToConvertStringIi_Approach1().minimumCost('abcdefgh', 'addddddd', ['bcd', 'defgh'], ['ddd', 'ddddd'], [100, 1578]) == -1
