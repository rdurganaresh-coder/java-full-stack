import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0273_integer_to_english_words/python'))

import pytest

from Solution0273_IntegerToEnglishWords_Approach3 import Solution0273_IntegerToEnglishWords_Approach3


def test_example1():
    assert Solution0273_IntegerToEnglishWords_Approach3().numberToWords(123) == 'One Hundred Twenty Three'


def test_example2():
    assert Solution0273_IntegerToEnglishWords_Approach3().numberToWords(12345) == 'Twelve Thousand Three Hundred Forty Five'


def test_example3():
    assert Solution0273_IntegerToEnglishWords_Approach3().numberToWords(1234567) == 'One Million Two Hundred Thirty Four Thousand Five Hundred Sixty Seven'
