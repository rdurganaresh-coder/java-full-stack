import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_3552_grid_teleportation_traversal/python'))

import pytest

from Solution3552_GridTeleportationTraversal_Approach3 import Solution3552_GridTeleportationTraversal_Approach3


def test_example1():
    assert Solution3552_GridTeleportationTraversal_Approach3().minMoves(['A..', '.A.', '...']) == 2


def test_example2():
    assert Solution3552_GridTeleportationTraversal_Approach3().minMoves(['.#...', '.#.#.', '.#.#.', '...#.']) == 13
