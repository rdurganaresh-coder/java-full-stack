import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0628_maximum_product_of_three_numbers/python'))

import pytest

from Solution0628_MaximumProductOfThreeNumbers_Approach3 import Solution0628_MaximumProductOfThreeNumbers_Approach3


def test_example1():
    assert Solution0628_MaximumProductOfThreeNumbers_Approach3().maximumProduct([1, 2, -3]) == -6


def test_example2():
    assert Solution0628_MaximumProductOfThreeNumbers_Approach3().maximumProduct([1, 2, 3, 4]) == 24


def test_example3():
    assert Solution0628_MaximumProductOfThreeNumbers_Approach3().maximumProduct([-1, -2, -3]) == -6
