import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0424_longest_repeating_character_replacement/python'))

import pytest

from Solution0424_LongestRepeatingCharacterReplacement import Solution0424_LongestRepeatingCharacterReplacement


def test_example1():
    assert Solution0424_LongestRepeatingCharacterReplacement().characterReplacement('ABAB', 2) == 4


def test_example2():
    assert Solution0424_LongestRepeatingCharacterReplacement().characterReplacement('AABABBA', 1) == 4
