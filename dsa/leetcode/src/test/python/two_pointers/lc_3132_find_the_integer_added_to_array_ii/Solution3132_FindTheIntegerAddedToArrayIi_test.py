import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_3132_find_the_integer_added_to_array_ii/python'))

import pytest

from Solution3132_FindTheIntegerAddedToArrayIi import Solution3132_FindTheIntegerAddedToArrayIi


def test_example1():
    assert Solution3132_FindTheIntegerAddedToArrayIi().minimumAddedInteger([4, 20, 16, 12, 8], [14, 18, 10]) == -2


def test_example2():
    assert Solution3132_FindTheIntegerAddedToArrayIi().minimumAddedInteger([3, 5, 5, 3], [7, 7]) == 2
