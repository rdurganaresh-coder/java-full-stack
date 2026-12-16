import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1844_replace_all_digits_with_characters/python'))

import pytest

from Solution1844_ReplaceAllDigitsWithCharacters_Approach1 import Solution1844_ReplaceAllDigitsWithCharacters_Approach1


def test_example1():
    assert Solution1844_ReplaceAllDigitsWithCharacters_Approach1().replaceDigits('a1c1e1') == 'abcdef'


def test_example2():
    assert Solution1844_ReplaceAllDigitsWithCharacters_Approach1().replaceDigits('a1b2c3d4e') == 'abbdcfdhe'
