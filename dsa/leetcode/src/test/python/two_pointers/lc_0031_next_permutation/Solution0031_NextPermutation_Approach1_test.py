import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0031_next_permutation/python'))

import pytest

from Solution0031_NextPermutation_Approach1 import Solution0031_NextPermutation_Approach1


def test_example1():
    assert Solution0031_NextPermutation_Approach1().nextPermutation([1, 2, 3]) == [1, 3, 2]


def test_example2():
    assert Solution0031_NextPermutation_Approach1().nextPermutation([3, 2, 1]) == [1, 2, 3]


def test_example3():
    assert Solution0031_NextPermutation_Approach1().nextPermutation([1, 1, 5]) == [1, 5, 1]
