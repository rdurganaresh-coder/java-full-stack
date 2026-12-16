import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0433_minimum_genetic_mutation/python'))

import pytest

from Solution0433_MinimumGeneticMutation_Approach2 import Solution0433_MinimumGeneticMutation_Approach2


def test_example1():
    assert Solution0433_MinimumGeneticMutation_Approach2().minMutation('AACCGGTT', 'AACCGGTA', ['AACCGGTA']) == 1


def test_example2():
    assert Solution0433_MinimumGeneticMutation_Approach2().minMutation('AACCGGTT', 'AAACGGTA', ['AACCGGTA', 'AACCGCTA', 'AAACGGTA']) == 2
