import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0242_valid_anagram/python'))

import pytest

from Solution0242_ValidAnagram_Approach2 import Solution0242_ValidAnagram_Approach2


def test_example1():
    assert Solution0242_ValidAnagram_Approach2().isAnagram('anagram', 'nagaram') == True


def test_example2():
    assert Solution0242_ValidAnagram_Approach2().isAnagram('rat', 'car') == False
