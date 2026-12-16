import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3084_count_substrings_starting_and_ending_with_given_character/python'))

import pytest

from Solution3084_CountSubstringsStartingAndEndingWithGivenCharacter import Solution3084_CountSubstringsStartingAndEndingWithGivenCharacter


def test_example1():
    assert Solution3084_CountSubstringsStartingAndEndingWithGivenCharacter().countSubstrings('abada', 'a') == 6


def test_example2():
    assert Solution3084_CountSubstringsStartingAndEndingWithGivenCharacter().countSubstrings('zzz', 'z') == 6
