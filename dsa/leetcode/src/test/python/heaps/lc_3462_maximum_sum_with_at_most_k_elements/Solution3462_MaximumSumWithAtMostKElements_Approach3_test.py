import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_3462_maximum_sum_with_at_most_k_elements/python'))

import pytest

from Solution3462_MaximumSumWithAtMostKElements_Approach3 import Solution3462_MaximumSumWithAtMostKElements_Approach3


def test_example1():
    assert Solution3462_MaximumSumWithAtMostKElements_Approach3().maxSum([[1, 2], [3, 4]], [1, 2], 2) == 7


def test_example2():
    assert Solution3462_MaximumSumWithAtMostKElements_Approach3().maxSum([[5, 3, 7], [8, 2, 6]], [2, 2], 3) == 21
