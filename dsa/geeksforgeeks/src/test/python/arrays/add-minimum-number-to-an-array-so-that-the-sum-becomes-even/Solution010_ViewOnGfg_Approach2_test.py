import sys
from pathlib import Path

import pytest

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../../solutions/arrays/add-minimum-number-to-an-array-so-that-the-sum-becomes-even/python'))

import Solution010_ViewOnGfg_Approach2


@pytest.mark.skip(reason="Write this case by hand: no runnable example could be generated")
def test_add_cases():
    pass
