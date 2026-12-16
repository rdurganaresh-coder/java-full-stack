import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1672_richest_customer_wealth/python'))

import pytest

from Solution1672_RichestCustomerWealth_Approach1 import Solution1672_RichestCustomerWealth_Approach1


def test_example1():
    assert Solution1672_RichestCustomerWealth_Approach1().maximumWealth([[1, 2, 3], [3, 2, 1]]) == 6


def test_example2():
    assert Solution1672_RichestCustomerWealth_Approach1().maximumWealth([[1, 5], [7, 3], [3, 5]]) == 10


def test_example3():
    assert Solution1672_RichestCustomerWealth_Approach1().maximumWealth([[2, 8, 7], [7, 1, 3], [1, 9, 5]]) == 17
