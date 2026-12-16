import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2415_reverse_odd_levels_of_binary_tree/python'))

import pytest

from Solution2415_ReverseOddLevelsOfBinaryTree_Approach2 import Solution2415_ReverseOddLevelsOfBinaryTree_Approach2


def test_example1():
    assert Solution2415_ReverseOddLevelsOfBinaryTree_Approach2().reverseOddLevels([2, 3, 5, 8, 13, 21, 34]) == [2, 5, 3, 8, 13, 21, 34]


def test_example2():
    assert Solution2415_ReverseOddLevelsOfBinaryTree_Approach2().reverseOddLevels([7, 13, 11]) == [7, 11, 13]


def test_example3():
    assert Solution2415_ReverseOddLevelsOfBinaryTree_Approach2().reverseOddLevels([0, 1, 2, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2]) == [0, 2, 1, 0, 0, 0, 0, 2, 2, 2, 2, 1, 1, 1, 1]
