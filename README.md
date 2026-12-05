# core-java

Revising core Java concepts, following along with *Core Java* Volume 1 (Fundamentals) and Volume 2 (Advanced Features) by Cay S. Horstmann.

## Project structure

The repository is organized chapter-wise, mirroring the books.

```
core-java/
├── vol1/
│   ├── ch01-introduction/
│   │   └── src/
│   ├── ch02-programming-environment/
│   │   └── src/
│   ├── ch03-fundamental-programming-structures/
│   │   └── src/
│   └── ...
├── vol2/
│   ├── ch01-streams/
│   │   └── src/
│   ├── ch02-input-and-output/
│   │   └── src/
│   └── ...
├── README.md
└── .gitignore
```

- `vol1/` and `vol2/` correspond to the two volumes.
- Each chapter directory is named `chNN-short-title`.
- Java sources live under `src/` in each chapter, using packages like `vol1.ch03.topic`.
- Compiled classes go to `out/` in the chapter directory and are git-ignored.
- Every chapter is self-contained and can be compiled and run independently.

## Setup

1. Install JDK 17 or newer.
2. Verify the installation:

```
java -version
javac -version
```

3. Clone the repository:

```
git clone https://github.com/sainikmandal/core-java.git
cd core-java
```

## Running programs

From a chapter directory, compile into `out/` and run by fully qualified class name.

```
cd vol1/ch03-fundamental-programming-structures
javac -d out src/vol1/ch03/hello/HelloWorld.java
java -cp out vol1.ch03.hello.HelloWorld
```

Compile every file in a chapter at once:

```
javac -d out $(find src -name "*.java")
```

Run a single file without a separate compile step:

```
java src/vol1/ch03/hello/HelloWorld.java
```
