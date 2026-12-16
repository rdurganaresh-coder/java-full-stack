import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3160_find_the_number_of_distinct_colors_among_the_balls/python'))

import pytest

from Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach3 import Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach3


def test_example1():
    assert Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach3().queryResults(4, [[1, 4], [2, 5], [1, 3], [3, 4]]) == [1, 2, 2, 3]


def test_example2():
    assert Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach3().queryResults(4, [[0, 1], [1, 2], [2, 2], [3, 4], [4, 5]]) == [1, 2, 2, 3, 4]
