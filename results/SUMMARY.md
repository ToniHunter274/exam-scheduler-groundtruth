# Ground truth (GitHub Actions run 49144444373)

Same bytecode (javac -source 1.7 -target 1.7), same data, run unchanged in each image.

```
=== tomcat:8.0-jre7 ===
java.version=1.7.0_181
visit order=[411, 223, 309, 444, 217, 415, 294, 189, 313, 126, 434]
slot 1: [411, 223, 294, 189]
slot 2: [309, 217, 415]
slot 3: [444, 126]
slot 4: [313]
slot 5: [434]
slots used=5

=== tomcat:7.0-jre8 ===
java.version=1.8.0_212
visit order=[434, 309, 294, 217, 313, 411, 444, 189, 126, 415, 223]
slot 1: [434, 294, 126, 223]
slot 2: [309, 217, 313]
slot 3: [411, 189]
slot 4: [444, 415]
slots used=4
```
