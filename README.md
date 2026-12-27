# myutils

A small Java package that makes reading runtime user input simple.

## Structure

```
myutils/
├── src/com/myutils/stdin/Keyboard.java
├── testcases/
├── dist/myutils.jar
└── classes/
```

## Usage

```java
import com.myutils.stdin.Keyboard;

public class Demo {
    public static void main(String[] args) {
        String name = Keyboard.readString("Name: ");
        int age = Keyboard.readInt("Age: ");
        System.out.println(name + " is " + age);
    }
}
```

Linux/macOS:

```bash
javac -cp dist/myutils.jar Demo.java
java -cp dist/myutils.jar:. Demo
```

Windows:

```bat
javac -cp dist\myutils.jar Demo.java
java -cp "dist\myutils.jar;." Demo
```

## Methods

Each method has a no-argument form and a `(String prompt)` form.

| Method | Behavior |
|---|---|
| `readString` | Returns the line as typed |
| `readByte`, `readShort`, `readInt`, `readLong` | Returns `0` on invalid input |
| `readFloat`, `readDouble` | Returns `0.0` on invalid input |
| `readChar` | Returns the first character, or `\0` for an empty line |
| `readBoolean` | Returns `true` only for "true" (any case) |

## Build

```bash
javac -d classes src/com/myutils/stdin/Keyboard.java
jar cf dist/myutils.jar -C classes com
```

## Known limitations

- Invalid numbers silently return zero.
- At end of input, `readString` returns `null`, and `readChar`, `readFloat` and `readDouble` throw `NullPointerException`.
