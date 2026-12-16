import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1920_build_array_from_permutation/python'))

import pytest

from Solution1920_BuildArrayFromPermutation_Approach3 import Solution1920_BuildArrayFromPermutation_Approach3


def test_example1():
    assert Solution1920_BuildArrayFromPermutation_Approach3().buildArray([0, 2, 1, 5, 3, 4]) == [0, 1, 2, 4, 5, 3]


def test_example2():
    assert Solution1920_BuildArrayFromPermutation_Approach3().buildArray([5, 0, 1, 2, 3, 4]) == [4, 5, 0, 1, 2, 3]
