import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_3403_find_the_lexicographically_largest_string_from_the_box_i/python'))

import pytest

from Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach2 import Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach2


def test_example1():
    assert Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach2().answerString('dbca', 2) == 'dbc'


def test_example2():
    assert Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach2().answerString('gggg', 4) == 'g'
