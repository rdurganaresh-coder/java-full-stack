import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2342_max_sum_of_a_pair_with_equal_sum_of_digits/python'))

import pytest

from Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach1 import Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach1


def test_example1():
    assert Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach1().maximumSum([18, 43, 36, 13, 7]) == 54


def test_example2():
    assert Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach1().maximumSum([10, 12, 19, 14]) == -1
