import psycopg2
import pytest

from students import add_student, average_grade, get_student


@pytest.fixture
def conn():
    connection = psycopg2.connect(
        host="localhost",
        dbname="tp",
        user="postgres",
        password="postgres",
    )
    with connection.cursor() as cur:
        cur.execute("TRUNCATE TABLE students RESTART IDENTITY;")
    connection.commit()
    yield connection
    connection.close()


def test_add_and_get_student(conn):
    add_student(conn, "Amel", 15)
    student = get_student(conn, "Amel")
    assert student == ("Amel", 15.0)


def test_get_nonexistent_student(conn):
    assert get_student(conn, "Inconnu") is None


def test_moyenne(conn):
    add_student(conn, "Amel", 10)
    add_student(conn, "Karim", 14)
    assert average_grade(conn) == 13.0
