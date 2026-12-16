import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2872_maximum_number_of_k_divisible_components/python'))

import pytest

from Solution2872_MaximumNumberOfKDivisibleComponents_Approach2 import Solution2872_MaximumNumberOfKDivisibleComponents_Approach2


def test_example1():
    assert Solution2872_MaximumNumberOfKDivisibleComponents_Approach2().maxKDivisibleComponents(5, [[0, 2], [1, 2], [1, 3], [2, 4]], [1, 8, 1, 4, 4], 6) == 2


def test_example2():
    assert Solution2872_MaximumNumberOfKDivisibleComponents_Approach2().maxKDivisibleComponents(7, [[0, 1], [0, 2], [1, 3], [1, 4], [2, 5], [2, 6]], [3, 0, 6, 1, 5, 2, 1], 3) == 3
