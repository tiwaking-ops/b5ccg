import json

diffs = [('title', 'printed "Centauri Fleet"', 'pool "Colonial Fleet (Centauri)"')]

for field, printed, pool in diffs:
    print('printed repr:', repr(printed))
    print('printed.split:', repr(printed.split(' ', 1)))
    print('printed.split[1]:', repr(printed.split(' ', 1)[1]))
    print('rstrip:', repr(printed.split(' ', 1)[1].rstrip('"')))
    result = f'printed "{printed.split(" ", 1)[1].rstrip("\"")}"'
    print('result:', result)
