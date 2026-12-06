#!/usr/bin/env python
"""Django's command-line utility for administrative tasks."""
import os
import sys


def main():
    """Run administrative tasks."""
    os.environ.setdefault('DJANGO_SETTINGS_MODULE', 'WEBBANHANG.settings')
    try:
        from django.core.management import execute_from_command_line
    except ImportError as exc:
        raise ImportError(
            "Couldn't import Django. Are you sure it's installed and "
            "available on your PYTHONPATH environment variable? Did you "
            "forget to activate a virtual environment?"
        ) from exc
    execute_from_command_line(sys.argv)


if __name__ == '__main__':
    main()


'''
Cach chay: 
Get-ChildItem -Path . -Filter manage.py -Recurse
cd "D:\File Hoc Tap\Kiểm thử phần mềm_Thầy Nguyễn Bá Duy\Giua Ky\Bai tap nhom\Bai tap nhom\1. phần mềm\CTUTSHOP\CTUTSHOP\WEBBANHANG"
python -m pip install django (Neu cai roi ==> bo qua code nay)
python manage.py runserver
Ctrl + C de dung server
'''