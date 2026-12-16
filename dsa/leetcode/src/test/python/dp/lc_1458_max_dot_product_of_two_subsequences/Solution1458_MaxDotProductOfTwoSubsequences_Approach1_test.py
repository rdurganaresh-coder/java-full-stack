import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1458_max_dot_product_of_two_subsequences/python'))

import pytest

from Solution1458_MaxDotProductOfTwoSubsequences_Approach1 import Solution1458_MaxDotProductOfTwoSubsequences_Approach1


def test_example1():
    assert Solution1458_MaxDotProductOfTwoSubsequences_Approach1().maxDotProduct([2, 1, -2, 5], [3, 0, -6]) == 18


def test_example2():
    assert Solution1458_MaxDotProductOfTwoSubsequences_Approach1().maxDotProduct([3, -2], [2, -6, 7]) == 21


def test_example3():
    assert Solution1458_MaxDotProductOfTwoSubsequences_Approach1().maxDotProduct([-1, -1], [1, 1]) == -1
