import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2207_maximize_number_of_subsequences_in_a_string/python'))

import pytest

from Solution2207_MaximizeNumberOfSubsequencesInAString_Approach2 import Solution2207_MaximizeNumberOfSubsequencesInAString_Approach2


def test_example1():
    assert Solution2207_MaximizeNumberOfSubsequencesInAString_Approach2().maximumSubsequenceCount('abdcdbc', 'ac') == 4


def test_example2():
    assert Solution2207_MaximizeNumberOfSubsequencesInAString_Approach2().maximumSubsequenceCount('aabb', 'ab') == 6
