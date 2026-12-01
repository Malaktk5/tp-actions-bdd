const { Client } = require("pg");
const { addStudent, getStudent, averageGrade } = require("./students");

let client;

beforeAll(async () => {
  client = new Client({
    host: "localhost",
    database: "tp",
    user: "postgres",
    password: "postgres",
  });
  await client.connect();
});

beforeEach(async () => {
  await client.query("TRUNCATE TABLE students RESTART IDENTITY;");
});

afterAll(async () => {
  await client.end();
});

test("add and get student", async () => {
  await addStudent(client, "Amel", 15);
  const student = await getStudent(client, "Amel");
  expect(student).not.toBeNull();
  expect(student.name).toBe("Amel");
  expect(student.grade).toBe(15);
});

test("get nonexistent student returns null", async () => {
  const student = await getStudent(client, "Inconnu");
  expect(student).toBeNull();
});

test("average grade", async () => {
  await addStudent(client, "Amel", 10);
  await addStudent(client, "Karim", 14);
  const avg = await averageGrade(client);
  expect(avg).toBe(12);
});
