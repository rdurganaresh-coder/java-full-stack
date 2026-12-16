import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1719_number_of_ways_to_reconstruct_a_tree/python'))

import pytest

from Solution1719_NumberOfWaysToReconstructATree_Approach2 import Solution1719_NumberOfWaysToReconstructATree_Approach2


def test_example1():
    assert Solution1719_NumberOfWaysToReconstructATree_Approach2().checkWays([[1, 2], [2, 3]]) == 1


def test_example2():
    assert Solution1719_NumberOfWaysToReconstructATree_Approach2().checkWays([[1, 2], [2, 3], [1, 3]]) == 2


def test_example3():
    assert Solution1719_NumberOfWaysToReconstructATree_Approach2().checkWays([[1, 2], [2, 3], [2, 4], [1, 5]]) == 0
