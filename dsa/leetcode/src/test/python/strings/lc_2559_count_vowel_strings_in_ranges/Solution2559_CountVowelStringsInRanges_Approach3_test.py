import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2559_count_vowel_strings_in_ranges/python'))

import pytest

from Solution2559_CountVowelStringsInRanges_Approach3 import Solution2559_CountVowelStringsInRanges_Approach3


def test_example1():
    assert Solution2559_CountVowelStringsInRanges_Approach3().vowelStrings(['aba', 'bcb', 'ece', 'aa', 'e'], [[0, 2], [1, 4], [1, 1]]) == [2, 3, 0]


def test_example2():
    assert Solution2559_CountVowelStringsInRanges_Approach3().vowelStrings(['a', 'e', 'i'], [[0, 2], [0, 1], [2, 2]]) == [3, 2, 1]
