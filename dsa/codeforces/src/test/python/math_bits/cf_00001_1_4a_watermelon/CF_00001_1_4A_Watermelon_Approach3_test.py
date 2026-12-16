import subprocess
import sys
from pathlib import Path

import pytest

SOLUTION = Path(__file__).resolve().parent / '../../../../main/java/codeforces/math_bits/cf_00001_1_4a_watermelon/python/CF_00001_1_4A_Watermelon_Approach3.py'


def normalize(text):
    return "\n".join(line.rstrip() for line in text.strip().splitlines())


@pytest.mark.parametrize("data, expected", [
    ('8\n', 'YES')
])
def test_sample(data, expected):
    run = subprocess.run([sys.executable, str(SOLUTION)], input=data, capture_output=True, text=True, timeout=10)
    assert run.returncode == 0, run.stderr
    assert normalize(run.stdout) == normalize(expected)
