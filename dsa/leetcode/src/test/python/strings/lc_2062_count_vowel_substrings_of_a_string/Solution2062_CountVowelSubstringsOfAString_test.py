import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2062_count_vowel_substrings_of_a_string/python'))

import pytest

from Solution2062_CountVowelSubstringsOfAString import Solution2062_CountVowelSubstringsOfAString


def test_example1():
    assert Solution2062_CountVowelSubstringsOfAString().countVowelSubstrings('aeiouu') == 2


def test_example2():
    assert Solution2062_CountVowelSubstringsOfAString().countVowelSubstrings('unicornarihan') == 0


def test_example3():
    assert Solution2062_CountVowelSubstringsOfAString().countVowelSubstrings('cuaieuouac') == 7
