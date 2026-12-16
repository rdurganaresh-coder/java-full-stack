import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2060_check_if_an_original_string_exists_given_two_encoded_strings/python'))

import pytest

from Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach1 import Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach1


def test_example1():
    assert Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach1().possiblyEquals('internationalization', 'i18n') == True


def test_example2():
    assert Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach1().possiblyEquals('l123e', '44') == True


def test_example3():
    assert Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach1().possiblyEquals('a5b', 'c5b') == False
