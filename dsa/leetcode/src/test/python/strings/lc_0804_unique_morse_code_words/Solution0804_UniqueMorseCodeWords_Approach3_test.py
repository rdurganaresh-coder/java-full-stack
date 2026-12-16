import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0804_unique_morse_code_words/python'))

import pytest

from Solution0804_UniqueMorseCodeWords_Approach3 import Solution0804_UniqueMorseCodeWords_Approach3


def test_example1():
    assert Solution0804_UniqueMorseCodeWords_Approach3().uniqueMorseRepresentations(['gin', 'zen', 'gig', 'msg']) == 2


def test_example2():
    assert Solution0804_UniqueMorseCodeWords_Approach3().uniqueMorseRepresentations(['a']) == 1
