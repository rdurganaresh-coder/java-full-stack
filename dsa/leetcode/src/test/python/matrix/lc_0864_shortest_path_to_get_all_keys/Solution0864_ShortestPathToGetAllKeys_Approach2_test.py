import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0864_shortest_path_to_get_all_keys/python'))

import pytest

from Solution0864_ShortestPathToGetAllKeys_Approach2 import Solution0864_ShortestPathToGetAllKeys_Approach2


def test_example1():
    assert Solution0864_ShortestPathToGetAllKeys_Approach2().shortestPathAllKeys(['@.a..', '###.#', 'b.A.B']) == 8


def test_example2():
    assert Solution0864_ShortestPathToGetAllKeys_Approach2().shortestPathAllKeys(['@..aA', '..B#.', '....b']) == 6


def test_example3():
    assert Solution0864_ShortestPathToGetAllKeys_Approach2().shortestPathAllKeys(['@Aa']) == -1
