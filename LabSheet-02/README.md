# Lab Sheet 02 – Java Programming

**Student Name:** Rudra  
**Language:** Java  
**JDK Requirement:** JDK 21 or higher

## About
This folder contains 30 individual Java programs for Lab Sheet 02. Each question is saved in a separate `.java` file. All programs are standalone and do not require a package declaration.

## Folder contents
- `Q01`–`Q03`: Arithmetic operators
- `Q04`–`Q05`: Unary operators
- `Q06`–`Q07`: Assignment operators
- `Q08`–`Q09`: Relational operators
- `Q10`–`Q11`: Logical operators
- `Q12`–`Q13`: Ternary operator
- `Q14`–`Q15`: Bitwise operators
- `Q16`–`Q17`: Shift operators
- `Q18`–`Q19`: for loop
- `Q20`–`Q21`: do-while loop
- `Q22`–`Q23`: while loop
- `Q24`–`Q25`: for-each loop
- `Q26`–`Q27`: switch-case
- `Q28`: continue statement
- `Q29`: break statement
- `Q30`: Mixed advanced operators and control statements

## How to compile and run
Open Terminal in this folder and run:

```bash
javac Q01_HeronTriangle.java
java Q01_HeronTriangle
```

Replace the filename and class name with the question you want to run. For example, for Question 2:

```bash
javac Q02_CompoundInterest.java
java Q02_CompoundInterest
```

Compile and run each file separately. Do not try to run all files together because each file has its own `main` method.

## Notes
- Question 2 is treated as the compound-interest program and Question 3 as the distance-between-two-points program, based on the assignment numbering.
- In Question 20, the sample password is `java123`; change the `correctPassword` value if your teacher has specified another password.
- In Question 30, “3rd bit” means bit position 3 when counting from the right (the mask is `1 << 2`).
- Question 29 stops when the generated number is 91, the only number from 1 to 100 divisible by both 7 and 13.
