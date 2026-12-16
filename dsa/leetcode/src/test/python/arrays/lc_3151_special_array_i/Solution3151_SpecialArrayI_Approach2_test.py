import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3151_special_array_i/python'))

import pytest

from Solution3151_SpecialArrayI_Approach2 import Solution3151_SpecialArrayI_Approach2


def test_example1():
    assert Solution3151_SpecialArrayI_Approach2().isArraySpecial([1]) == True


def test_example2():
    assert Solution3151_SpecialArrayI_Approach2().isArraySpecial([2, 1, 4]) == True


def test_example3():
    assert Solution3151_SpecialArrayI_Approach2().isArraySpecial([4, 3, 1, 6]) == False
