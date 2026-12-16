import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1382_balance_a_binary_search_tree/python'))

import pytest

from Solution1382_BalanceABinarySearchTree_Approach3 import Solution1382_BalanceABinarySearchTree_Approach3


def test_example1():
    assert Solution1382_BalanceABinarySearchTree_Approach3().balanceBST([1, None, 2, None, 3, None, 4, None, None]) == [2, 1, 3, None, None, None, 4]


def test_example2():
    assert Solution1382_BalanceABinarySearchTree_Approach3().balanceBST([2, 1, 3]) == [2, 1, 3]
