import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1639_number_of_ways_to_form_a_target_string_given_a_dictionary/python'))

import pytest

from Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach1 import Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach1


def test_example1():
    assert Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach1().numWays(['acca', 'bbbb', 'caca'], 'aba') == 6


def test_example2():
    assert Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach1().numWays(['abba', 'baab'], 'bab') == 4
