import urllib.request
import re

html = urllib.request.urlopen('http://localhost:8080/verify-stats.html').read().decode('utf-8')

if 'onclick="loadSaved()"' in html:
    print('Load Previous Save button OK')
else:
    print('Load Previous Save button MISSING')

if 'onclick="openReportModal()"' in html:
    print('Generate Report button OK')
else:
    print('Generate Report button MISSING')

# Check for loadSaved function
if 'function loadSaved()' in html:
    print('loadSaved function exists')
else:
    print('loadSaved function MISSING')

# Check for openReportModal function
if 'function openReportModal()' in html:
    print('openReportModal function exists')
else:
    print('openReportModal function MISSING')

# Check for modal
if 'id="reportModal"' in html:
    print('Report modal exists')
else:
    print('Report modal MISSING')