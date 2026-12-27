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

//Then generally what you might have seen,people making the Java folder structure as pom xml,this kind of stuff,right?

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
//     │       ├── utils
//     │       │   └── com
//     │       │       └── example
//     │       │           └── lib
//     │       │               └── Greeting.java
//     │       └── workspace
//     └── README.md

// 15 directories, 13 files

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

// Now what bazel says that if you want to bazel to technically work,in the root directory,you have to make a workspace file with file name 'WORKSPACE' with no extension name
//And as of now ,you do not need to do anything with this workspace file because there is no third-party code interaction,so you can keep this code empty,but for now this workspace file is going to stay here in BazelProject
//The moment you will create a WORKSPACE file,you can see the system is already making some module.bazel file ,module.bazel.lock file
//Some extra files will be also created because Bazel is getting set up in my machine.
//So ignore all of these files,just that you need to keep a workspace file in case you also want third party interaction like you want to download some things from third party,then maybe workspace and all will  be required but existence of  these files required so you can say it is a boilerplate that you need.
//And technically this is not the important part of bazel.
//What bazel says that in order to configure the build system of bazel,you have to create a file called as the 'build' file.
//This is very similar to you pom.xml that you might have seen in Maven or let's say the gradle file that you might have seen in gradle and all.
//But this build file is very interesting.
//And this is going to help you in order to structure a lot of things in your code
//So lets see how we can make a build file.
//So lets say we are going to go inside this lib folder so where we should make this particular 'build' file.
//So inside the utils folder,I am going to create a new file,and i will call it as a 'build' file.
//You can call it as build.bazel or you can just name it 'build'.Anything will work.
//If you just name it 'build',then also 'bazel' will be able to recognize it.
//If you make a build.bazel file ,then  also bazel will be able to recognize it.

//
//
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