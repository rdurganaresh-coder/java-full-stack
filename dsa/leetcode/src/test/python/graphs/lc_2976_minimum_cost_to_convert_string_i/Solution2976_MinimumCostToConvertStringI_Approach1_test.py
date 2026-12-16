import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_2976_minimum_cost_to_convert_string_i/python'))

import pytest

from Solution2976_MinimumCostToConvertStringI_Approach1 import Solution2976_MinimumCostToConvertStringI_Approach1


def test_example1():
    assert Solution2976_MinimumCostToConvertStringI_Approach1().minimumCost('abcd', 'acbe', ['a', 'b', 'c', 'c', 'e', 'd'], ['b', 'c', 'b', 'e', 'b', 'e'], [2, 5, 5, 1, 2, 20]) == 28


def test_example2():
    assert Solution2976_MinimumCostToConvertStringI_Approach1().minimumCost('aaaa', 'bbbb', ['a', 'c'], ['c', 'b'], [1, 2]) == 12


def test_example3():
    assert Solution2976_MinimumCostToConvertStringI_Approach1().minimumCost('abcd', 'abce', ['a'], ['e'], [10000]) == -1
