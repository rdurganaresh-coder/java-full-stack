import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2516_take_k_of_each_character_from_left_and_right/python'))

import pytest

from Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach2 import Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach2


def test_example1():
    assert Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach2().takeCharacters('aabaaaacaabc', 2) == 8


def test_example2():
    assert Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach2().takeCharacters('a', 1) == -1
