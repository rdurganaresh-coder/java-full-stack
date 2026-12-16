import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2149_rearrange_array_elements_by_sign/python'))

import pytest

from Solution2149_RearrangeArrayElementsBySign_Approach1 import Solution2149_RearrangeArrayElementsBySign_Approach1


def test_example1():
    assert Solution2149_RearrangeArrayElementsBySign_Approach1().rearrangeArray([3, 1, -2, -5, 2, -4]) == [3, -2, 1, -5, 2, -4]


def test_example2():
    assert Solution2149_RearrangeArrayElementsBySign_Approach1().rearrangeArray([-1, 1]) == [1, -1]
