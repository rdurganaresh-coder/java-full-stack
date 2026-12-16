import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_3478_choose_k_elements_with_maximum_sum/python'))

import pytest

from Solution3478_ChooseKElementsWithMaximumSum_Approach2 import Solution3478_ChooseKElementsWithMaximumSum_Approach2


def test_example1():
    assert Solution3478_ChooseKElementsWithMaximumSum_Approach2().findMaxSum([4, 2, 1, 5, 3], [10, 20, 30, 40, 50], 2) == [80, 30, 0, 80, 50]


def test_example2():
    assert Solution3478_ChooseKElementsWithMaximumSum_Approach2().findMaxSum([2, 2, 2, 2], [3, 1, 2, 3], 1) == [0, 0, 0, 0]
