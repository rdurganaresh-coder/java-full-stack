import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2828_check_if_a_string_is_an_acronym_of_words/python'))

import pytest

from Solution2828_CheckIfAStringIsAnAcronymOfWords_Approach1 import Solution2828_CheckIfAStringIsAnAcronymOfWords_Approach1


def test_example1():
    assert Solution2828_CheckIfAStringIsAnAcronymOfWords_Approach1().isAcronym(['alice', 'bob', 'charlie'], 'abc') == True


def test_example2():
    assert Solution2828_CheckIfAStringIsAnAcronymOfWords_Approach1().isAcronym(['an', 'apple'], 'a') == False


def test_example3():
    assert Solution2828_CheckIfAStringIsAnAcronymOfWords_Approach1().isAcronym(['never', 'gonna', 'give', 'up', 'on', 'you'], 'ngguoy') == True
