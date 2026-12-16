import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_3152_special_array_ii/python'))

import pytest

from Solution3152_SpecialArrayIi_Approach1 import Solution3152_SpecialArrayIi_Approach1


def test_example1():
    assert Solution3152_SpecialArrayIi_Approach1().isArraySpecial([3, 4, 1, 2, 6], [[0, 4]]) == [False]


def test_example2():
    assert Solution3152_SpecialArrayIi_Approach1().isArraySpecial([4, 3, 1, 6], [[0, 2], [2, 3]]) == [False, True]
