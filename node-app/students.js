async function addStudent(client, name, grade) {
  await client.query(
    "INSERT INTO students (name, grade) VALUES ($1, $2);",
    [name, grade]
  );
}

async function getStudent(client, name) {
  const res = await client.query(
    "SELECT name, grade FROM students WHERE name = $1;",
    [name]
  );
  if (res.rows.length === 0) {
    return null;
  }
  return {
    name: res.rows[0].name,
    grade: Number(res.rows[0].grade),
  };
}

async function averageGrade(client) {
  const res = await client.query("SELECT AVG(grade) AS avg FROM students;");
  return Number(res.rows[0].avg);
}

module.exports = { addStudent, getStudent, averageGrade };
