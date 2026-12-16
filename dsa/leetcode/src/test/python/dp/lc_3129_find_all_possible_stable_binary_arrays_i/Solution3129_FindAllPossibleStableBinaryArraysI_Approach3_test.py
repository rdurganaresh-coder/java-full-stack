import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3129_find_all_possible_stable_binary_arrays_i/python'))

import pytest

from Solution3129_FindAllPossibleStableBinaryArraysI_Approach3 import Solution3129_FindAllPossibleStableBinaryArraysI_Approach3


def test_example1():
    assert Solution3129_FindAllPossibleStableBinaryArraysI_Approach3().numberOfStableArrays(1, 1, 2) == 2


def test_example2():
    assert Solution3129_FindAllPossibleStableBinaryArraysI_Approach3().numberOfStableArrays(1, 2, 1) == 1


def test_example3():
    assert Solution3129_FindAllPossibleStableBinaryArraysI_Approach3().numberOfStableArrays(3, 3, 2) == 14
