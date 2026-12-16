import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0062_unique_paths/python'))

import pytest

from Solution0062_UniquePaths_Approach2 import Solution0062_UniquePaths_Approach2


def test_example1():
    assert Solution0062_UniquePaths_Approach2().uniquePaths(3, 7) == 28


def test_example2():
    assert Solution0062_UniquePaths_Approach2().uniquePaths(3, 2) == 3
