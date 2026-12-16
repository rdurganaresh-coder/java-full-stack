import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_3090_maximum_length_substring_with_two_occurrences/python'))

import pytest

from Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach3 import Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach3


def test_example1():
    assert Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach3().maximumLengthSubstring('bcbbbcba') == 4


def test_example2():
    assert Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach3().maximumLengthSubstring('aaaa') == 2
