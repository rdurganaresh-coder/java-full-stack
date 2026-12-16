import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2309_greatest_english_letter_in_upper_and_lower_case/python'))

import pytest

from Solution2309_GreatestEnglishLetterInUpperAndLowerCase import Solution2309_GreatestEnglishLetterInUpperAndLowerCase


def test_example1():
    assert Solution2309_GreatestEnglishLetterInUpperAndLowerCase().greatestLetter('lEeTcOdE') == 'E'


def test_example2():
    assert Solution2309_GreatestEnglishLetterInUpperAndLowerCase().greatestLetter('arRAzFif') == 'R'


def test_example3():
    assert Solution2309_GreatestEnglishLetterInUpperAndLowerCase().greatestLetter('AbCdEfGhIjK') == ''
