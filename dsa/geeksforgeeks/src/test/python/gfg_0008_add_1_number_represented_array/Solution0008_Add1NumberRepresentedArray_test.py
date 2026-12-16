import sys
from pathlib import Path

import pytest

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../main/java/gfg/gfg_0008_add_1_number_represented_array/python'))

import Solution0008_Add1NumberRepresentedArray


@pytest.mark.skip(reason="Write this case by hand: no runnable example could be generated")
def test_add_cases():
    pass
