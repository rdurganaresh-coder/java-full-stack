import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0649_dota2_senate/python'))

import pytest

from Solution0649_Dota2Senate import Solution0649_Dota2Senate


def test_example1():
    assert Solution0649_Dota2Senate().predictPartyVictory('RD') == 'Radiant'


def test_example2():
    assert Solution0649_Dota2Senate().predictPartyVictory('RDD') == 'Dire'
