
package com.myutils.stdin;

import java.io.*;

public class Keyboard {

    private static BufferedReader bufferedReader;

    static {
        bufferedReader = new BufferedReader(new InputStreamReader(System.in));
    }

    private Keyboard() {
    }

    public static String readString() {
        String line = "";

        try {
            line = bufferedReader.readLine();
        } catch (IOException ioe) {
            
        }

        return line;
    }

    public static String readString(String prompt) {
        System.out.print(prompt);
        return readString();
    }

    public static long readLong() {
        long value = 0;

        try {
            value = Long.parseLong(readString());
        } catch (NumberFormatException numberFormatException) {
            
        }

        return value;
    }

    public static long readLong(String prompt) {
        System.out.print(prompt);
        return readLong();
    }

    public static int readInt() {
        int value = 0;

        try {
            value = Integer.parseInt(readString());
        } catch (NumberFormatException numberFormatException) {
            
        }

        return value;
    }

    public static int readInt(String prompt) {
        System.out.print(prompt);
        return readInt();
    }

    public static short readShort() {
        short value = 0;

        try {
            value = Short.parseShort(readString());
        } catch (NumberFormatException numberFormatException) {
            
        }

        return value;
    }

    public static short readShort(String prompt) {
        System.out.print(prompt);
        return readShort();
    }

    public static byte readByte() {
        byte value = 0;

        try {
            value = Byte.parseByte(readString());
        } catch (NumberFormatException numberFormatException) {
           
        }

        return value;
    }

    public static byte readByte(String prompt) {
        System.out.print(prompt);
        return readByte();
    }

    public static float readFloat() {
        float value = 0.0f;

        try {
            value = Float.parseFloat(readString());
        } catch (NumberFormatException numberFormatException) {
            
        }

        return value;
    }

    public static float readFloat(String prompt) {
        System.out.print(prompt);
        return readFloat();
    }

    public static double readDouble() {
        double value = 0.0;

        try {
            value = Double.parseDouble(readString());
        } catch (NumberFormatException numberFormatException) {
            
        }

        return value;
    }

    public static double readDouble(String prompt) {
        System.out.print(prompt);
        return readDouble();
    }

    public static char readChar() {
        char value = (char) 0;

        String line = readString();

        if (line.length() > 0)
            value = line.charAt(0);

        return value;
    }

    public static char readChar(String prompt) {
        System.out.print(prompt);
        return readChar();
    }

    public static boolean readBoolean() {
        boolean value = false;

        value = Boolean.parseBoolean(readString());

        return value;
    }

    public static boolean readBoolean(String prompt) {
        System.out.print(prompt);
        return readBoolean();
    }
}
