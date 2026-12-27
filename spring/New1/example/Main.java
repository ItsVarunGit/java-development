//First part
//let use sayHello() method of Hello
//Class in this file package new2.lib.Hello.java
//,how we can do that
//,there is main method in class Main

//-------------------------------------------------------------------------------------------------------------------------------------------       

// package New2.lib;

//-------------------------------------------------------------------------------------------------------------------------------------------       


//line no 10
//changing the path of this package structure completly
//before
//package New2.example;

//after
package example;

//-------------------------------------------------------------------------------------------------------------------------------------------       

// line no 22
import lib.Hello; //this time while importing Class,only lib package is called,not New2 package as complete path
import lib.Payment;
import lib.UPIPayment;

//-------------------------------------------------------------------------------------------------------------------------------------------       

// import New2.lib.Hello;

public class Main {

    public static void main(String[] args) {
        System.out.println("Everything is fine");
        

        // lets see if we can run this code
        // ,javac Main.java ->this command give error -> cant find
        // symbol,symbol:variable Hello ,location:class Main
        // ,this gives error because nobody compiled the Hello.class for you
        // and it was in different package,so javac was not able to look at it
        // ,because javac can't look at outside folder of current working directory in
        // CLI
        // ,so Hello.java was not compiled separately,and javac didnot get the path of
        // Hello.java,so javac was not able to find it
        // -------------------------------------------------------------------------------------------------------------------------------------------

        // in world of java,pakage is as close as to folder,
        // it is just that package has a visibility,
        // that everything that we put in the same package is easily
        // visible from the other classes in same package,
        // so it is just a package visibility as would as keeping it
        // as a folder with just a visibility aspect

        // -------------------------------------------------------------------------------------------------------------------------------------------

        // question:so the hello class in different package,that why
        // it was not able to compile,how can we solve this issue?
        // go one folder back: command-> cd ..

        // i am not into the example folder,
        // we are in folder new2 (our project folder)
        // ,to check current working directory use this command:-> pwd
        // ,now from my project folder,if i have to compiled my Main.java file
        // ,i will do:- javac example/Main.java
        // ,but if we try to execute the code,

        // then error is:-example/Main.java:6: error: package New2.lib does not exist
        // import New2.lib.Hello;
        // ^
        // example/Main.java:77: error: cannot find symbol
        // Hello.sayHello(); //this will call the sayhello method from the hello class
        // in the lib package
        // ^
        // symbol: variable Hello
        // location: class Main
        // 2 errors

        // this error mean we cant technically able not to find corresponding symbol,
        // that mean we are not able to compile your Main.class as of now,

        // lets keep cli for a moment,lets check,are we able to run this code from vs
        // code,
        // same error:Exception in thread "main" java.lang.Error: Unresolved compilation
        // problem:
        // Hello cannot be resolved

        // at New2.example.Main.main(Main.java:87)

        // this error means our file Main.java cant be compiled.
        // this code structure is not running for us as of now,
        // thats the bottom line we can say

        // -------------------------------------------------------------------------------------------------------------------------------------------

        // Moral of this complete exercise is that
        // because we have multiple files is here,
        // untill or unless,we compiled all the file,
        // and make sure they are visible to each other
        // till that time,it will be slightly and harder affair to make a multi file
        // project
        // ,and in no world,we can have all the files in same package,
        // why?just think about it.if we bring all files in same package,
        // the problem will be ,in some world,you are able to put all code in same
        // package,
        // but what about third party packages/dependencies,some code might be still
        // there,
        // that you have not written and you might like to download from internet and
        // use it,
        // what will happen in that particular case?means because of the fact that we
        // have kept everything
        // in the same package,there can still be situation where ,we might have to
        // ensure that third party package
        // are still being used so they should also be compiled separately and then used
        // in our package,
        // so of course,making a multifile project is not a very simple affair.

        // So lets try play with code to understand something,

        // go to line no 10.

        // -------------------------------------------------------------------------------------------------------------------------------------------

        // Hello.sayHello(); // this will call the sayhello method from the hello class in the lib package

        // -------------------------------------------------------------------------------------------------------------------------------------------

        
        Hello.sayHello();
        //Go to 22
        //so our code runs with external package,means we did able to run a multifile project
        //we will talk about how this worked?
        // this time javac was able to searh lib package because it 
        // was working and searhing in root directory New2 which contains
        //  lib pacakge and thats why we didnot have to mention full adress of lib
        


        //in deeper dive
        //there are 2 situation

        //1st situation:we are compiling from the root folder(New2) of the project
        //i.it tries to find lib package in root folder
        //ii.Is there any lib package ? Yes


        //2nd situation:we are compiling from the example package
        //i.It tries to technically find a lib package
        //2.Is there any lib package?No : Hence error emerged



        //Moral of the story:-It is not very hard to maintain a multifile project
        //It just that you probably need to compile project from right folder
        //or right set of paths,and things will work out for you.
        

        //What happened earlier
        //earlies the packages were more slightly different,
        // so earlier package was New2 and New2 package was out of reach for javac because new2 was root folder and 
        //javac was woring under a package under root package that's why
        
        // previous case 1(1st situation):if you have multi-file project then you need to take care of path,if you puth path in wrong way,
        //bcz if package is not present in same path,then you have to give the path of the package and then handle
        //things accordingly.
        // but even if your path is also sorted,and your code succeed in compilation
        //, there is still a issue that can occur which is slighly a bit more problematic,
        //those error are not dangerous which can be caught and shown by compiler,
        //the errors which are not directly visible or are not thrown directly at your face can be slightly a bit more problematic.
        //Let me show you a example, in Payment.java in lib package in root package New2

        
        // -------------------------------------------------------------------------------------------------------------------------------------------

        Payment p=new UPIPayment();
        p.pay();
        

        // -------------------------------------------------------------------------------------------------------------------------------------------


        // System.out.println("'ending the code'");
    }
}
