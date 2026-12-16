import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3541_find_most_frequent_vowel_and_consonant/python'))

import pytest

from Solution3541_FindMostFrequentVowelAndConsonant_Approach1 import Solution3541_FindMostFrequentVowelAndConsonant_Approach1


def test_example1():
    assert Solution3541_FindMostFrequentVowelAndConsonant_Approach1().maxFreqSum('successes') == 6


def test_example2():
    assert Solution3541_FindMostFrequentVowelAndConsonant_Approach1().maxFreqSum('aeiaeia') == 3
