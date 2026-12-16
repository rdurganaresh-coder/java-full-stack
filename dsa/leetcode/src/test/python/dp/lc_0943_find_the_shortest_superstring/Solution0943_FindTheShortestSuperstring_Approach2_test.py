import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0943_find_the_shortest_superstring/python'))

import pytest

from Solution0943_FindTheShortestSuperstring_Approach2 import Solution0943_FindTheShortestSuperstring_Approach2


def test_example1():
    assert Solution0943_FindTheShortestSuperstring_Approach2().shortestSuperstring(['alex', 'loves', 'leetcode']) == 'alexlovesleetcode'


def test_example2():
    assert Solution0943_FindTheShortestSuperstring_Approach2().shortestSuperstring(['catg', 'ctaagt', 'gcta', 'ttca', 'atgcatc']) == 'gctaagttcatgcatc'
