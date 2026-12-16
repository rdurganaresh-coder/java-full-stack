import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3536_maximum_product_of_two_digits/python'))

import pytest

from Solution3536_MaximumProductOfTwoDigits_Approach2 import Solution3536_MaximumProductOfTwoDigits_Approach2


def test_example1():
    assert Solution3536_MaximumProductOfTwoDigits_Approach2().maxProduct(31) == 3


def test_example2():
    assert Solution3536_MaximumProductOfTwoDigits_Approach2().maxProduct(22) == 4


def test_example3():
    assert Solution3536_MaximumProductOfTwoDigits_Approach2().maxProduct(124) == 8
