/*
 * Copyright (c) 2026 Russ Jackson.
 * This software is the intellectual property of Russ Jackson.
 * All Rights Reserved.
 */
package org.hawksoft.j21.explore.p1;

/**
 * Created at 10:45 AM on 2026-01-13
 *
 * @author Russ Jackson
 */
public class SomeClass {

    public SomeClass() {
        // default constructor
        String myString = "  abc \n";
        System.out.println(myString.length());
        System.out.println(myString.strip().length());
        System.out.println(myString.trim().length());
    } // constructor

} // class SomeClass
