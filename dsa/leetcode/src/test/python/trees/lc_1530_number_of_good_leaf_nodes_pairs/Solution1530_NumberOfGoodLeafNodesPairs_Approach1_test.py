import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1530_number_of_good_leaf_nodes_pairs/python'))

import pytest

from Solution1530_NumberOfGoodLeafNodesPairs_Approach1 import Solution1530_NumberOfGoodLeafNodesPairs_Approach1


def test_example1():
    assert Solution1530_NumberOfGoodLeafNodesPairs_Approach1().countPairs([1, 2, 3, None, 4], 3) == 1


def test_example2():
    assert Solution1530_NumberOfGoodLeafNodesPairs_Approach1().countPairs([1, 2, 3, 4, 5, 6, 7], 3) == 2


def test_example3():
    assert Solution1530_NumberOfGoodLeafNodesPairs_Approach1().countPairs([7, 1, 4, 6, None, 5, 3, None, None, None, None, None, 2], 3) == 1
