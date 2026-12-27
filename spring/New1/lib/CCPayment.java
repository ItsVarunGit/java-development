//Part 3
package lib;

public class CCPayment implements Payment {
    // -------------------------------------------------------------------------------------------------------------------------------------------

    // This class is not overriding signature or pay() method of interface 'Payment'
    // ,so this class will gonna throw error

    // suppose there are thousands of files in package lib ,and this file CCPayment
    // is one among 1000
    // And it should be ideally throw a error on your face,that this class is not
    // properly implemented the payment
    // interface,that should technically be a error

    // but what happen actually,but this file never imported in Main file ,the root
    // file of project,so javac never cared
    // about it,hence this file stayed in your project,but not being used in your
    // project as of now,when you run the project
    // this file wont concern you,so may be it is a test file,so there are two
    // files,one is original and other is testing file
    // this which is used to test main logic,when you going to run your file and
    // your main logic,but you are not gonna run your
    // test,but let say there is a test file which has compilation problem,you never
    // run that file and you ingored that error,
    // and you pushed that code,that can break a lot of things in the production and
    // lets say your pipeline and all.
    // Point is that when you make a project,it matters a lot that even if there are
    // classes as of known being are not used
    // but can used in future,those classes should also be read ,seen and compiled
    // properly to ensure that nothing breaks.

    // In meta,google,uber,etc. they call their pull request as 'diffs' which is a
    // concept ,
    // In google ,'CL' is used for term "pull request term" .Full form of CL is
    // 'changelist'.
    // in most of these companies, the concept is that suppose you has to make a
    // feature
    // then you dont raise one pull request that has all the code of that feature,
    // because the feature can be big,and lets say if you pushed all the code of
    // feature
    // in one pull request,then it will be a big pain for the reviewers,they cant
    // review
    // such big pull requests,so what these companies do is,they expect you to have
    // small diffs
    // or small CLs or in simple terms small pull requests,when you make small pull
    // requests,
    // may be there some pull request which might not be complete,they are some part
    // of your final logic.
    // for eg,you might raises 5 pull request ,and probably the last 5th pull
    // request is the one which
    // has the final running code,and initial three or four pull request will might
    // has dummy code or lets say some initial
    // sets of classes.Those pull request might have some code,which is still
    // failing,but you have raised pull request,
    // and if ignore by reviewer also,if you have merged that pull request,and as of
    // now,you have not merged your
    // final running, absolute correct running tested pull request,it can start
    // breaking the project.
    // so in a software lifecycle,you cant afford ingoring classes.and thats the
    // problem we are facing because of this class.

    // that's why we have to take care a lot of about path and all.

    // so we have solution for this problem that how not to get our project broken.

    // Mechanism:-
    // Compiling a big project together.
    // This compilation should include all files created by us+third party libraries
    // we are depended on(managing dependencies)

    // this concept is not a new concept,since a long period of time,we have kept a
    // lot of software with us that help us to manage these things,
    // and in the coding world,and we refers these softwares as build tools.
    // Build Tools are the software that can do these both works:compilation of
    // (third parties libraries and all created files by us)

    // Build tools examples:-brew,apt-get,choco.

    // -------------------------------------------------------------------------------------------------------------------------------------------

    // Behind the scene,there is a software which do dependency management for
    // you.even
    // if you do create some files or you are taking the code files on third
    // party,there is
    // some code that your code depends on.May be i write a Main file and i write a
    // another
    // file on which my main file dependent on,thats dependency management.
    // And the moment you have to do dependency management, there have been so many
    // software that do dependency management at different-different levels,for
    // example,
    // brew,apt-get,chocolatey,windows installer,etc,this is going to do dependency
    // management
    // of software installation in your machine.In the coding world,build tools are
    // the one
    // that do dependency management for you.Famous build tools that we might aware
    // about,
    // ecosystem have their build tools,for java ecosystem->(Maven ,gradle),for
    // nodejs
    // ecosystem->NPM,
    // for ecosystem of python->PIP.In different-different ecosystems,there are like
    // Ruby's
    // ecosystem has Bundler.These build tools are software that is going to ensure
    // that
    // you are able to compile all different-different files which are may be your
    // own created
    // in different-different folders , packages,modules ,etc or may be some third
    // party ones.
    // And give you a final running executable,that what are build tools.There are
    // companies
    // and organizations are who create build tools ,so through out the course,the
    // main build tool
    // we are going to use will be gradle (modern and stable) containing interesting
    // capabilities.

    // But today ,we will talk about a different build tool,so google is notoriously
    // known to make
    // eveything in house.There are companies like Meta,Amazon,Google,etc which are
    // known to do
    // these kind of stuffs.So interestingly,there is a open-source build tool
    // created
    // by google ,so it is pretty much stable.And this build toolsis only build
    // tool
    // that you will find in every internal codebase of google.And it is not only
    // used
    // by google,there are other companies who use it,like Uber.And This build tool
    // is
    // Bazel.So bazel is a build tool developed by google and used by a good set of
    // companies,pretty much those set of companies which are kind of like very big
    // and have use cases for bazel.

    // But interestingly,what can happen is that maybe you join a company which has
    // neither
    // Maven nor gradel nor NPM nor Bazel,but make some other build tool.For
    // example,Meta
    // has its own build tool,which is Buck.But Uber use Bazel alot.

    // Other point is that ,we need to make sure that we understand the concept of
    // the
    // build tool and maybe explore a couple of build tools. To understand and
    // ensure that we
    // are understanding the first level of project development.Understanding build
    // tools
    // is like first level of project development.You dont need to become like a
    // rocket
    // scientist of build tools.You just need to know like how to interact with one
    // .

    // In this project, we are going to use Gradle

    // -------------------------------------------------------------------------------------------------------------------------------------------

    // Lets see a project build with Bazel.

    // what is Bazel and why we need it?And Lets see a project build with Bazel.
    // Bazel is fast,correct.You can choose both of these-Fast and Correct.
    // When You have to go through a training phase in Google(around 3
    // weeks),Microsoft
    // ,Uber,Meta ,Amazon after joining these companies to learn different
    // technologies and
    // tools used at these companies which are different from regular open source
    // ones.

    // At google,there are training with 3-4 hour of sessions which tells how to
    // code at google.
    // Because writing code at google is also a very different scenario.Same thing
    // happens at
    // other companies like mirosoft,uber,meta,etc.Everyone has their own set of
    // onboarding
    // scenario.If you want to teach in those sessions,you have to be a teaching
    // assistant
    // for two or three sessions,and then you can teach.A person has taught any new
    // noogler
    // of those batches on how to use Bazel.Bazel build tool and Google ecosystem is
    // very
    // good.

    // -------------------------------------------------------------------------------------------------------------------------------------------

    // Lets talk about bazel,a few important things to tell new noogler(googler)
    // that
    // bazel is actually two things-

    // i.very fast ,just think about it,If let's say there
    // is a software which is going to take all of your project files,third-party
    // dependencies,compiles it,and then gives you a running executable.It can take
    // time,
    // And interesingly,If you see,a lot of companies face this issue that a lot of
    // devs
    // time is actually wasted in building the project(Ask about it to android and
    // ios
    // devs,because they waste a lot of time because they have written the code now
    // they
    // have to build the project).Building the project can take 10 minutes,15
    // minutes,
    // those are very crucial minutes.So what problem Bazel wanted to solve
    // was,Bazel
    // wanted to make sure that it is extremely,extremely fast.So what Bazel does
    // is?
    // Bazel uses very heavy level of caching.So lets say there are 1000 files.It
    // will
    // take a lot of time to build the project for the first time.Or at least as
    // fast
    // as fast as possible it can do,it will do,but it will still take good amount
    // of
    // time in the first compile,for the first build.Then after that,if you rebuild
    // the
    // project,it is not going to take a lot of time,time,right?It will very heavily
    // optimize things altogether and similar thing is done by gradle and maven as
    // well.
    // And let's say if you only change one file or maybe some part of the file,
    // It is only going to focus on recompiling the dependencies and the main
    // changed
    // code instead of recompiling everything.So it is kind of like very fast.That's
    // the first important thing.

    // The second very important thing that Bazel provides is being multilingual.
    // You can use Bazel for a java,c++,go,android,ios and whatnot.Like majority of
    // the
    // ecosystems that you see in most of the companies,Bazel can be a build tool
    // for
    // that.So if you want to make a go project,you can use Bazel.If you want to
    // make a
    // java project,you can use bazel,that's an interesting part.And you can see
    // rebuild
    // only
    // what's necessary,get fast incremental builds with Bazel advanced local and
    // distributed cache.So these were the two very important things that you need
    // to know.

    // And of course,Maven ,Gradle and other build systems have also improved
    // themselves a lot.
    // But trust me on this,the scale at which code is written at companies like
    // Meta,Uber
    // ,Google ,the scale at which the code is written is very high.And that's why
    // these
    // companies make their own build tools or maybe use something like Bazel.So
    // even like at google and at Meta at these kind of companies,your have
    // different version control systems also.They dont use Git because again the
    // same
    // issue.Git is also pretty scalable.Good number of companies do use it.But the
    // scale at which code is written at Google,Git is not the super optimized
    // solution
    // for that.
    // So that's why these companies do make their own in-house solution and
    // sometimes
    // when the solution is very stable,very favorable,then they also open source
    // it.Bazel is one of those products altogether.If you know bazel in and
    // out,then you can be in a team where some team members are working on a java
    // project,some are working on a go project,and you will be able to help both of
    // them.Or maybe one team with C++,you will be able to help both them also.So
    // that's the best part of bazel.And that's what we are going to see as well.
    //We are going to see that how we can set up a very small project using Bazel.

    // -------------------------------------------------------------------------------------------------------------------------------------------

}
