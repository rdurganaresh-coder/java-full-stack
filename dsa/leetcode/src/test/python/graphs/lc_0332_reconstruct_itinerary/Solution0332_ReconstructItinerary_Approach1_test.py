import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_0332_reconstruct_itinerary/python'))

import pytest

from Solution0332_ReconstructItinerary_Approach1 import Solution0332_ReconstructItinerary_Approach1


def test_example1():
    assert Solution0332_ReconstructItinerary_Approach1().findItinerary([['MUC', 'LHR'], ['JFK', 'MUC'], ['SFO', 'SJC'], ['LHR', 'SFO']]) == ['JFK', 'MUC', 'LHR', 'SFO', 'SJC']


def test_example2():
    assert Solution0332_ReconstructItinerary_Approach1().findItinerary([['JFK', 'SFO'], ['JFK', 'ATL'], ['SFO', 'ATL'], ['ATL', 'JFK'], ['ATL', 'SFO']]) == ['JFK', 'ATL', 'JFK', 'SFO', 'ATL', 'SFO']
