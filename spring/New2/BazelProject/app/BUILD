<!--part 3  -->

<!-- Another build file -->

<!-- And you can see there is now one build file in /home/varun-tiwari
 /Desktop/spring/New2/BazelProject/app folder and one build file in /home/
 varun-tiwari/Desktop/spring/New2/BazelProject/utils  folder-->

<!--The build file of /home/varun-tiwari/Desktop/spring/New2/Bazel
Project/utils folder  is going to define this utils as a separate 
project which has a java library.-->

<!-- One thing ,one project can have multiple separate libraries -->

<!-- Like you can have three,four files together as one library,
 then other three-four library to ensure proper segregation,
 those kind of things you can technically do.-->

<!--But in /home/varun-tiwari/Desktop/spring/New2/BazelProject/app/com/example/main
 folder you do not want a java library as of now,maybe you have some files that
  act as a library ,but the important file is '/home/varun-tiwari/Desktop/spring/
  New2/BazelProject/app/com/example/main/Main.java',and that's an executable file-->

<!--Because /home/varun-tiwari/Desktop/spring/
  New2/BazelProject/app/com/example/main/Main.java is an executable file,you will
  be getting a final executable binary outfit.   -->
<!-- So how do you define a final executable file? -->
<!-- You say java_binary() -->
<!-- And then you give the name of this binary as App -->
<!-- And then again,similarly you give sources,and sources are part of binary -->

<!-- srcs and name is part of syntax of these binaries -->
<!--  -->
<!-- Line 34 -->java_binary(
    name="app",
    srcs=["com/example/main/Main.java"]
)


<!-- with this four lines you made this one project within having final executable file() inside it -->


<!-- ------------------------------------------------------------------------------------------------------------- -->
 

<!-- One important thing:As of now ,these two projects(/home/varun-tiwari/Desktop/spring/New2/BazelProject/app) and (spring/New2/BazelProject/utils) are not connected because you can see.
 Here(line 34) I have nowhere talked about anything around Greeting.java -->
 <!-- We'will see how we are going to correct it -->
  <!-- But this is the basic bare minimum setup of a build file in bazelw -->
  

