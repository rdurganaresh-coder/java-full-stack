import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2615_sum_of_distances/python'))

import pytest

from Solution2615_SumOfDistances_Approach3 import Solution2615_SumOfDistances_Approach3


def test_example1():
    assert Solution2615_SumOfDistances_Approach3().distance([1, 3, 1, 1, 2]) == [5, 0, 3, 4, 0]


def test_example2():
    assert Solution2615_SumOfDistances_Approach3().distance([0, 5, 3]) == [0, 0, 0]
