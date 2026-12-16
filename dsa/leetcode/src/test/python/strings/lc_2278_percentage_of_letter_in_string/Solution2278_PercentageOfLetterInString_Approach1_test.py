import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2278_percentage_of_letter_in_string/python'))

import pytest

from Solution2278_PercentageOfLetterInString_Approach1 import Solution2278_PercentageOfLetterInString_Approach1


def test_example1():
    assert Solution2278_PercentageOfLetterInString_Approach1().percentageLetter('foobar', 'o') == 33


def test_example2():
    assert Solution2278_PercentageOfLetterInString_Approach1().percentageLetter('jjjj', 'k') == 0
