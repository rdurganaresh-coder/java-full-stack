import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2351_first_letter_to_appear_twice/python'))

import pytest

from Solution2351_FirstLetterToAppearTwice import Solution2351_FirstLetterToAppearTwice


def test_example1():
    assert Solution2351_FirstLetterToAppearTwice().repeatedCharacter('abccbaacz') == 'c'


def test_example2():
    assert Solution2351_FirstLetterToAppearTwice().repeatedCharacter('abcdd') == 'd'
