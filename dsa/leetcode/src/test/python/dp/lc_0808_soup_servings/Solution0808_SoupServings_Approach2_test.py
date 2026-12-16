import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0808_soup_servings/python'))

import pytest

from Solution0808_SoupServings_Approach2 import Solution0808_SoupServings_Approach2


def test_example1():
    assert Solution0808_SoupServings_Approach2().soupServings(50) == pytest.approx(0.625, abs=1e-5)


def test_example2():
    assert Solution0808_SoupServings_Approach2().soupServings(100) == pytest.approx(0.71875, abs=1e-5)
