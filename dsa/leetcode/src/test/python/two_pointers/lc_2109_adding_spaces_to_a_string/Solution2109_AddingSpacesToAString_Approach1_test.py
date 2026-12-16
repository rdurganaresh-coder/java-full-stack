import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2109_adding_spaces_to_a_string/python'))

import pytest

from Solution2109_AddingSpacesToAString_Approach1 import Solution2109_AddingSpacesToAString_Approach1


def test_example1():
    assert Solution2109_AddingSpacesToAString_Approach1().addSpaces('LeetcodeHelpsMeLearn', [8, 13, 15]) == 'Leetcode Helps Me Learn'


def test_example2():
    assert Solution2109_AddingSpacesToAString_Approach1().addSpaces('icodeinpython', [1, 5, 7, 9]) == 'i code in py thon'


def test_example3():
    assert Solution2109_AddingSpacesToAString_Approach1().addSpaces('spacing', [0, 1, 2, 3, 4, 5, 6]) == ' s p a c i n g'
