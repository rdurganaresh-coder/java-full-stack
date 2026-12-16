import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0961_n_repeated_element_in_size_2n_array/python'))

import pytest

from Solution0961_NRepeatedElementInSize2nArray_Approach1 import Solution0961_NRepeatedElementInSize2nArray_Approach1


def test_example1():
    assert Solution0961_NRepeatedElementInSize2nArray_Approach1().repeatedNTimes([1, 2, 3, 3]) == 3


def test_example2():
    assert Solution0961_NRepeatedElementInSize2nArray_Approach1().repeatedNTimes([2, 1, 2, 5, 3, 2]) == 2


def test_example3():
    assert Solution0961_NRepeatedElementInSize2nArray_Approach1().repeatedNTimes([5, 1, 5, 2, 5, 3, 5, 4]) == 5
