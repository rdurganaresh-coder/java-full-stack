import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3393_count_paths_with_the_given_xor_value/python'))

import pytest

from Solution3393_CountPathsWithTheGivenXorValue_Approach3 import Solution3393_CountPathsWithTheGivenXorValue_Approach3


def test_example1():
    assert Solution3393_CountPathsWithTheGivenXorValue_Approach3().countPathsWithXorValue([[2, 1, 5], [7, 10, 0], [12, 6, 4]], 11) == 3


def test_example2():
    assert Solution3393_CountPathsWithTheGivenXorValue_Approach3().countPathsWithXorValue([[1, 3, 3, 3], [0, 3, 3, 2], [3, 0, 1, 1]], 2) == 5


def test_example3():
    assert Solution3393_CountPathsWithTheGivenXorValue_Approach3().countPathsWithXorValue([[1, 1, 1, 2], [3, 0, 3, 2], [3, 0, 2, 2]], 10) == 0
