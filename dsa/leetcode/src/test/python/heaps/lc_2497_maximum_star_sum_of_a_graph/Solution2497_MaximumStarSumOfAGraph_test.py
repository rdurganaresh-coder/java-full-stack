import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2497_maximum_star_sum_of_a_graph/python'))

import pytest

from Solution2497_MaximumStarSumOfAGraph import Solution2497_MaximumStarSumOfAGraph


def test_example1():
    assert Solution2497_MaximumStarSumOfAGraph().maxStarSum([1, 2, 3, 4, 10, -10, -20], [[0, 1], [1, 2], [1, 3], [3, 4], [3, 5], [3, 6]], 2) == 16


def test_example2():
    assert Solution2497_MaximumStarSumOfAGraph().maxStarSum([-5], [], 0) == -5
