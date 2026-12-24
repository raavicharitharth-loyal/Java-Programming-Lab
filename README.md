# Java Programming Lab

A collection of Java lab exercises for B.Tech CSE (AI & ML).

## Programs (in lab order)

| Order | Program | Topic |
|---|---|---|
| 1 | [StudentMarksAndGrade.java](Basic/StudentMarksAndGrade.java) | Student marks and grade calculation |
| 2 | [EvenOddPositiveNegative.java](Basic/EvenOddPositiveNegative.java) | Check whether a number is positive/negative/zero and even/odd |

## Repository structure

```text
Java-Programming-Lab/
├── Basic/
│   ├── StudentMarksAndGrade.java
│   └── EvenOddPositiveNegative.java
├── LICENSE
└── README.md
```

## Running a program

Open the project in Eclipse, or compile from the repository root:

```bash
javac -d . Basic/StudentMarksAndGrade.java
java Basic.StudentMarksAndGrade
```

For the second program:

```bash
javac -d . Basic/EvenOddPositiveNegative.java
java Basic.EvenOddPositiveNegative
```

Each Java source file is stored in the `Basic/` directory to match its `package Basic;` declaration.