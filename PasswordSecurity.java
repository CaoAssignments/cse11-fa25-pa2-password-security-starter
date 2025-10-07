/*
 * Name: 
 * Email:
 * PID: 
 * Sources used: 
 * 
 * This file contains the starter file for CSE 11 PA2: PasswordSecurity
 * This an introduction to loops and Strings in Java.
 */

import java.util.Scanner;

/**
 * The class prompts and reads a password from user input. Then prints its 
 * strength along with a suggested password if it is not "string" enough 
 * according to a set of rules.
 */
public class PasswordSecurity {
    private static final String PROMPT_MESSAGE = "Please enter a password: ";
    private static final String TOO_SHORT_MESSAGE = "Password is too short";
    private static final String VERY_WEAK_MESSAGE = 
            "Password strength: very weak";
    private static final String WEAK_MESSAGE = "Password strength: weak";
    private static final String MEDIUM_MESSAGE = "Password strength: medium";
    private static final String STRONG_MESSAGE = "Password strength: strong";
    private static final String SUGGESTION_MESSAGE = 
            "Here is a suggested stronger password: ";
    private static final String PREPEND_TEXT = "Ucsd";
    private static final String APPEND_SYMBOLS = "#$";

    private static final int MINIMUM_LENGTH = 8;
    private static final int NUM_CATEGORIES_VERY_WEAK = 1;
    private static final int NUM_CATEGORIES_WEAK = 2;
    private static final int NUM_CATEGORIES_MEDIUM = 3;
    private static final int NUM_CATEGORIES_STRONG = 4;
    private static final int MIN_LETTER_COUNT = 2;
    private static final int INSERT_INTERVAL = 3;
    private static final int MODULO_VALUE = 10;

    /**
     * The main method for PasswordSecurity. It prompts user input and prints
     * the input password strength and a suggested password if applicable.
     * @param args command line args (not used)
     */
    public static void main (String[] args) {

    }
}