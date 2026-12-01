def add_student(conn, name, grade):
    with conn.cursor() as cur:
        cur.execute(
            "INSERT INTO students (name, grade) VALUES (%s, %s);",
            (name, grade),
        )
    conn.commit()


def get_student(conn, name):
    with conn.cursor() as cur:
        cur.execute(
            "SELECT name, grade FROM students WHERE name = %s;",
            (name,),
        )
        row = cur.fetchone()
    if row is None:
        return None
    return (row[0], float(row[1]))


def average_grade(conn):
    with conn.cursor() as cur:
        cur.execute("SELECT AVG(grade) FROM students;")
        result = cur.fetchone()[0]
    return float(result) if result is not None else 0.0
