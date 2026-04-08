package Lessons.StringClass;

public class String1
{
    public static void main(String[]args)
    {
        char[] helloArray = { 'h', 'e', 'l', 'l', 'o', '.'};
        int [] number = {10, 20, 30, 40};
        byte [] number1 = {97, 98, 99, 100};
        String helloString = new String(helloArray);
        //String helloString1 = new String(number); will not work, no suitable constructor
        String helloString1 = new String(number1);

        System.out.println(helloString);
        System.out.println(helloArray);
        System.out.println(number);
        System.out.println(helloString1);

        String s1 = new String();
        System.out.println(s1);
    }
}

/*
-if it is a character it will combine them
-if it is an integer it will give you the memory address

line number 12 converts numbers into the askII charset.

line number 19 creates an object with no string, display an empty string (default constructor)
 */