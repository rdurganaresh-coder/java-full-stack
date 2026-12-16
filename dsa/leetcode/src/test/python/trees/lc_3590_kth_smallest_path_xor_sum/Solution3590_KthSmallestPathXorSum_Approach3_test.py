import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3590_kth_smallest_path_xor_sum/python'))

import pytest

from Solution3590_KthSmallestPathXorSum_Approach3 import Solution3590_KthSmallestPathXorSum_Approach3


def test_example1():
    assert Solution3590_KthSmallestPathXorSum_Approach3().kthSmallest([-1, 0, 0], [1, 1, 1], [[0, 1], [0, 2], [0, 3]]) == [0, 1, -1]


def test_example2():
    assert Solution3590_KthSmallestPathXorSum_Approach3().kthSmallest([-1, 0, 1], [5, 2, 7], [[0, 1], [1, 2], [1, 3], [2, 1]]) == [0, 7, -1, 0]
