import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2467_most_profitable_path_in_a_tree/python'))

import pytest

from Solution2467_MostProfitablePathInATree_Approach2 import Solution2467_MostProfitablePathInATree_Approach2


def test_example1():
    assert Solution2467_MostProfitablePathInATree_Approach2().mostProfitablePath([[0, 1], [1, 2], [1, 3], [3, 4]], 3, [-2, 4, 2, -4, 6]) == 6


def test_example2():
    assert Solution2467_MostProfitablePathInATree_Approach2().mostProfitablePath([[0, 1]], 1, [-7280, 2350]) == -7280
