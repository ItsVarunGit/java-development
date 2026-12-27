// #Part 1
//-------------------------------------------------------------------------
//Bazel claims that it tries to keep things simple and you
//  need very less time to onboard yourself to Bazel.
//-------------------------------------------------------------------------

//We will use vscode as of now,because again,
// I dont want any ID capabilities to kick in because 
// we want to ensure that we also know how to develop 
// code without the magic of ID because we just saw that the moment you 
// start coding without IDEs,things are not going to be very straightforward.

//So we'll see if there is something that can make things right for us

//So lets see how a Bazel project is technically going to work.

//Lets first set up a basic java project and then we will add some capabilities of Bazel into it

//So first thing first,what I'm going to do is i'm going to,let's say,create an app folder inside and
//apart from the app folder,i'm going to create one more folder,let's say utils or lib anything you can.

//Then generally what you might have seen,people making the Java folder structure as form example,this kind of stuff,right?

//So I'll make maybe let's say a similar kind of a structure.
//folder structure : (Use command-> tree)
// .
// └── spring
//     ├── New1
//     │   ├── example
//     │   │   ├── Main.class
//     │   │   └── Main.java
//     │   └── lib
//     │       ├── CCPayment.java
//     │       ├── Hello.class
//     │       ├── Hello.java
//     │       ├── Payment.class
//     │       ├── Payment.java
//     │       ├── UPIPayment.class
//     │       └── UPIPayment.java
//     ├── New2
//     │   └── BazelProject
//     │       ├── app
//     │       │   └── com
//     │       │       └── example
//     │       │           └── main
//     │       │               └── Main.java
//     │       └── utils
//     │           └── com
//     │               └── example
//     │                   └── lib
//     │                       └── Greeting.java
//     └── README.md

// 15 directories, 12 files

//We don't want to be in a situation where we care about another path and should stay in a folder to compile.
//Lets just think about it,If you want to compile the main,you dont want to be in a situation that ,okay,
//always you should be in outside of the folder,you don't want to be into that kind of like a situation right so.
//You can define whatever level of  packaging you want.


//-------------------------------------------------------------------------

//Now what Bazel says that if you want to initialize a bazel project.
//First and the foremost thing,That Bazol actually expects you to do this.
//Bazel expects you to do a cetain set of files,for example.
//And first of all, you need to have Bazel installed in your machine also.
//

//-------------------------------------------------------------------------


package com.example.main;

import com.example.lib.Greeting;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello from the main class!");
        Greeting.SayHello("Hello from the Greeting class!");
    }
}