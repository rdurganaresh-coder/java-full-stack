import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0966_vowel_spellchecker/python'))

import pytest

from Solution0966_VowelSpellchecker_Approach2 import Solution0966_VowelSpellchecker_Approach2


def test_example1():
    assert Solution0966_VowelSpellchecker_Approach2().spellchecker(['KiTe', 'kite', 'hare', 'Hare'], ['kite', 'Kite', 'KiTe', 'Hare', 'HARE', 'Hear', 'hear', 'keti', 'keet', 'keto']) == ['kite', 'KiTe', 'KiTe', 'Hare', 'hare', '', '', 'KiTe', '', 'KiTe']


def test_example2():
    assert Solution0966_VowelSpellchecker_Approach2().spellchecker(['yellow'], ['YellOw']) == ['yellow']
