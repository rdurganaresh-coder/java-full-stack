import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_3399_smallest_substring_with_identical_characters_ii/python'))

import pytest

from Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3 import Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3


def test_example1():
    assert Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3().minLength('000001', 1) == 2


def test_example2():
    assert Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3().minLength('0000', 2) == 1


def test_example3():
    assert Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3().minLength('0101', 0) == 1
