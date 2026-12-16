import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2433_find_the_original_array_of_prefix_xor/python'))

import pytest

from Solution2433_FindTheOriginalArrayOfPrefixXor import Solution2433_FindTheOriginalArrayOfPrefixXor


def test_example1():
    assert Solution2433_FindTheOriginalArrayOfPrefixXor().findArray([5, 2, 0, 3, 1]) == [5, 7, 2, 3, 2]


def test_example2():
    assert Solution2433_FindTheOriginalArrayOfPrefixXor().findArray([13]) == [13]
