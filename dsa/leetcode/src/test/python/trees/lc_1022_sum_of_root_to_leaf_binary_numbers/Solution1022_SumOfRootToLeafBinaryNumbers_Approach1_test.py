import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1022_sum_of_root_to_leaf_binary_numbers/python'))

import pytest

from Solution1022_SumOfRootToLeafBinaryNumbers_Approach1 import Solution1022_SumOfRootToLeafBinaryNumbers_Approach1


def test_example1():
    assert Solution1022_SumOfRootToLeafBinaryNumbers_Approach1().sumRootToLeaf([1, 0, 1, 0, 1, 0, 1]) == 22


def test_example2():
    assert Solution1022_SumOfRootToLeafBinaryNumbers_Approach1().sumRootToLeaf([0]) == 0
