import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1971_find_if_path_exists_in_graph/python'))

import pytest

from Solution1971_FindIfPathExistsInGraph import Solution1971_FindIfPathExistsInGraph


def test_example1():
    assert Solution1971_FindIfPathExistsInGraph().validPath(3, [[0, 1], [1, 2], [2, 0]], 0, 2) == True


def test_example2():
    assert Solution1971_FindIfPathExistsInGraph().validPath(6, [[0, 1], [0, 2], [3, 5], [5, 4], [4, 3]], 0, 5) == False
