<?php

function addStudent(PDO $pdo, string $name, float $grade): void
{
    $stmt = $pdo->prepare('INSERT INTO students (name, grade) VALUES (:name, :grade);');
    $stmt->execute(['name' => $name, 'grade' => $grade]);
}

function getStudent(PDO $pdo, string $name): ?array
{
    $stmt = $pdo->prepare('SELECT name, grade FROM students WHERE name = :name;');
    $stmt->execute(['name' => $name]);
    $row = $stmt->fetch(PDO::FETCH_ASSOC);
    if ($row === false) {
        return null;
    }
    return [
        'name' => $row['name'],
        'grade' => (float) $row['grade'],
    ];
}

function averageGrade(PDO $pdo): float
{
    $stmt = $pdo->query('SELECT AVG(grade) FROM students;');
    return (float) $stmt->fetchColumn();
}
