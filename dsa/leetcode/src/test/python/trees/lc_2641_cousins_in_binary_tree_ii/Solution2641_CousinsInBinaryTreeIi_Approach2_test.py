import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2641_cousins_in_binary_tree_ii/python'))

import pytest

from Solution2641_CousinsInBinaryTreeIi_Approach2 import Solution2641_CousinsInBinaryTreeIi_Approach2


def test_example1():
    assert Solution2641_CousinsInBinaryTreeIi_Approach2().replaceValueInTree([5, 4, 9, 1, 10, None, 7]) == [0, 0, 0, 7, 7, None, 11]


def test_example2():
    assert Solution2641_CousinsInBinaryTreeIi_Approach2().replaceValueInTree([3, 1, 2]) == [0, 0, 0]
