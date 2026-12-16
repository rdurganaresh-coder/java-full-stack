import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1837_sum_of_digits_in_base_k/python'))

import pytest

from Solution1837_SumOfDigitsInBaseK_Approach2 import Solution1837_SumOfDigitsInBaseK_Approach2


def test_example1():
    assert Solution1837_SumOfDigitsInBaseK_Approach2().sumBase(34, 6) == 9


def test_example2():
    assert Solution1837_SumOfDigitsInBaseK_Approach2().sumBase(10, 10) == 1
