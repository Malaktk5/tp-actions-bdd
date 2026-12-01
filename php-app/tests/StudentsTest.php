<?php

use PHPUnit\Framework\TestCase;

require_once __DIR__ . '/../Students.php';

final class StudentsTest extends TestCase
{
    private PDO $pdo;

    protected function setUp(): void
    {
        $this->pdo = new PDO(
            'pgsql:host=localhost;dbname=tp',
            'postgres',
            'postgres',
            [PDO::ATTR_ERRMODE => PDO::ERRMODE_EXCEPTION]
        );
        $this->pdo->exec('TRUNCATE TABLE students RESTART IDENTITY;');
    }

    public function testAddAndGetStudent(): void
    {
        addStudent($this->pdo, 'Amel', 15);
        $student = getStudent($this->pdo, 'Amel');
        $this->assertSame(['name' => 'Amel', 'grade' => 15.0], $student);
    }

    public function testGetNonexistentStudent(): void
    {
        $this->assertNull(getStudent($this->pdo, 'Inconnu'));
    }

    public function testAverageGrade(): void
    {
        addStudent($this->pdo, 'Amel', 10);
        addStudent($this->pdo, 'Karim', 14);
        $this->assertSame(12.0, averageGrade($this->pdo));
    }
}
