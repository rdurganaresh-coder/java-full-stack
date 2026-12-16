import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0953_verifying_an_alien_dictionary/python'))

import pytest

from Solution0953_VerifyingAnAlienDictionary_Approach1 import Solution0953_VerifyingAnAlienDictionary_Approach1


def test_example1():
    assert Solution0953_VerifyingAnAlienDictionary_Approach1().isAlienSorted(['hello', 'leetcode'], 'hlabcdefgijkmnopqrstuvwxyz') == True


def test_example2():
    assert Solution0953_VerifyingAnAlienDictionary_Approach1().isAlienSorted(['word', 'world', 'row'], 'worldabcefghijkmnpqstuvxyz') == False


def test_example3():
    assert Solution0953_VerifyingAnAlienDictionary_Approach1().isAlienSorted(['apple', 'app'], 'abcdefghijklmnopqrstuvwxyz') == False
