import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1594_maximum_non_negative_product_in_a_matrix/python'))

import pytest

from Solution1594_MaximumNonNegativeProductInAMatrix_Approach3 import Solution1594_MaximumNonNegativeProductInAMatrix_Approach3


def test_example1():
    assert Solution1594_MaximumNonNegativeProductInAMatrix_Approach3().maxProductPath([[-1, -2, -3], [-2, -3, -3], [-3, -3, -2]]) == -1


def test_example2():
    assert Solution1594_MaximumNonNegativeProductInAMatrix_Approach3().maxProductPath([[1, -2, 1], [1, -2, 1], [3, -4, 1]]) == 8


def test_example3():
    assert Solution1594_MaximumNonNegativeProductInAMatrix_Approach3().maxProductPath([[1, 3], [0, -4]]) == 0
