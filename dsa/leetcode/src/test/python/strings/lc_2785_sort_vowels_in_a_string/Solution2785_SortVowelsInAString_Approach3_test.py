import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2785_sort_vowels_in_a_string/python'))

import pytest

from Solution2785_SortVowelsInAString_Approach3 import Solution2785_SortVowelsInAString_Approach3


def test_example1():
    assert Solution2785_SortVowelsInAString_Approach3().sortVowels('lEetcOde') == 'lEOtcede'


def test_example2():
    assert Solution2785_SortVowelsInAString_Approach3().sortVowels('lYmpH') == 'lYmpH'
