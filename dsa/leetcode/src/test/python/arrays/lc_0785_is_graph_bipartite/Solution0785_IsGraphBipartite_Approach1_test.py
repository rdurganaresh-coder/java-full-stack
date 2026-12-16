import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0785_is_graph_bipartite/python'))

import pytest

from Solution0785_IsGraphBipartite_Approach1 import Solution0785_IsGraphBipartite_Approach1


def test_example1():
    assert Solution0785_IsGraphBipartite_Approach1().isBipartite([[1, 2, 3], [0, 2], [0, 1, 3], [0, 2]]) == False


def test_example2():
    assert Solution0785_IsGraphBipartite_Approach1().isBipartite([[1, 3], [0, 2], [1, 3], [0, 2]]) == True
