import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_3298_count_substrings_that_can_be_rearranged_to_contain_a_string_ii/python'))

import pytest

from Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi_Approach1 import Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi_Approach1


def test_example1():
    assert Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi_Approach1().validSubstringCount('bcca', 'abc') == 1


def test_example2():
    assert Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi_Approach1().validSubstringCount('abcabc', 'abc') == 10


def test_example3():
    assert Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi_Approach1().validSubstringCount('abcabc', 'aaabc') == 0
