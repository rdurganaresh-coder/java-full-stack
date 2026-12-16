import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2379_minimum_recolors_to_get_k_consecutive_black_blocks/python'))

import pytest

from Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach1 import Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach1


def test_example1():
    assert Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach1().minimumRecolors('WBBWWBBWBW', 7) == 3


def test_example2():
    assert Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach1().minimumRecolors('WBWBBBW', 2) == 0
