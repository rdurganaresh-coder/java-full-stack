import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0060_permutation_sequence/python'))

import pytest

from Solution0060_PermutationSequence import Solution0060_PermutationSequence


def test_example1():
    assert Solution0060_PermutationSequence().getPermutation(3, 3) == '213'


def test_example2():
    assert Solution0060_PermutationSequence().getPermutation(4, 9) == '2314'


def test_example3():
    assert Solution0060_PermutationSequence().getPermutation(3, 1) == '123'
