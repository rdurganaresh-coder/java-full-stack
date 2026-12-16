import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2122_recover_the_original_array/python'))

import pytest

from Solution2122_RecoverTheOriginalArray_Approach2 import Solution2122_RecoverTheOriginalArray_Approach2


def test_example1():
    assert Solution2122_RecoverTheOriginalArray_Approach2().recoverArray([2, 10, 6, 4, 8, 12]) == [3, 7, 11]


def test_example2():
    assert Solution2122_RecoverTheOriginalArray_Approach2().recoverArray([1, 1, 3, 3]) == [2, 2]


def test_example3():
    assert Solution2122_RecoverTheOriginalArray_Approach2().recoverArray([5, 435]) == [220]
