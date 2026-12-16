import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_3297_count_substrings_that_can_be_rearranged_to_contain_a_string_i/python'))

import pytest

from Solution3297_CountSubstringsThatCanBeRearrangedToContainAStringI import Solution3297_CountSubstringsThatCanBeRearrangedToContainAStringI


def test_example1():
    assert Solution3297_CountSubstringsThatCanBeRearrangedToContainAStringI().validSubstringCount('bcca', 'abc') == 1


def test_example2():
    assert Solution3297_CountSubstringsThatCanBeRearrangedToContainAStringI().validSubstringCount('abcabc', 'abc') == 10


def test_example3():
    assert Solution3297_CountSubstringsThatCanBeRearrangedToContainAStringI().validSubstringCount('abcabc', 'aaabc') == 0
