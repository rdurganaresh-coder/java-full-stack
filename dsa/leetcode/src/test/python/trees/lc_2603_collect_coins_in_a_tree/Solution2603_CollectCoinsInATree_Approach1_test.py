import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2603_collect_coins_in_a_tree/python'))

import pytest

from Solution2603_CollectCoinsInATree_Approach1 import Solution2603_CollectCoinsInATree_Approach1


def test_example1():
    assert Solution2603_CollectCoinsInATree_Approach1().collectTheCoins([1, 0, 0, 0, 0, 1], [[0, 1], [1, 2], [2, 3], [3, 4], [4, 5]]) == 2


def test_example2():
    assert Solution2603_CollectCoinsInATree_Approach1().collectTheCoins([0, 0, 0, 1, 1, 0, 0, 1], [[0, 1], [0, 2], [1, 3], [1, 4], [2, 5], [5, 6], [5, 7]]) == 2
