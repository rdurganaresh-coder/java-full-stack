import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_3584_maximum_product_of_first_and_last_elements_of_a_subsequence/python'))

import pytest

from Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach3 import Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach3


def test_example1():
    assert Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach3().maximumProduct([-1, -9, 2, 3, -2, -3, 1], 1) == 81


def test_example2():
    assert Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach3().maximumProduct([1, 3, -5, 5, 6, -4], 3) == 20


def test_example3():
    assert Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach3().maximumProduct([2, -1, 2, -6, 5, 2, -5, 7], 2) == 35
