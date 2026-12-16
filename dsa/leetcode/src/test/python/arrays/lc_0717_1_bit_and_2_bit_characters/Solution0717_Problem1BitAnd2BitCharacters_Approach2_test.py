import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0717_1_bit_and_2_bit_characters/python'))

import pytest

from Solution0717_Problem1BitAnd2BitCharacters_Approach2 import Solution0717_Problem1BitAnd2BitCharacters_Approach2


def test_example1():
    assert Solution0717_Problem1BitAnd2BitCharacters_Approach2().isOneBitCharacter([1, 0, 0]) == True


def test_example2():
    assert Solution0717_Problem1BitAnd2BitCharacters_Approach2().isOneBitCharacter([1, 1, 1, 0]) == False
