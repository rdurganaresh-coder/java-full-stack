import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0775_global_and_local_inversions/python'))

import pytest

from Solution0775_GlobalAndLocalInversions_Approach1 import Solution0775_GlobalAndLocalInversions_Approach1


def test_example1():
    assert Solution0775_GlobalAndLocalInversions_Approach1().isIdealPermutation([1, 0, 2]) == True


def test_example2():
    assert Solution0775_GlobalAndLocalInversions_Approach1().isIdealPermutation([1, 2, 0]) == False
