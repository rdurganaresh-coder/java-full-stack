import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0790_domino_and_tromino_tiling/python'))

import pytest

from Solution0790_DominoAndTrominoTiling_Approach1 import Solution0790_DominoAndTrominoTiling_Approach1


def test_example1():
    assert Solution0790_DominoAndTrominoTiling_Approach1().numTilings(3) == 5


def test_example2():
    assert Solution0790_DominoAndTrominoTiling_Approach1().numTilings(1) == 1
