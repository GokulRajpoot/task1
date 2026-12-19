public class Welcome{
    public static void main(String []args){
        System.out.println("welcome file");
        System.out.println("start code here");
    }
}

// shivamtestuser@Shivams-MacBook-Air basic % git init
// Initialized empty Git repository in /Users/shivamtestuser/DCL/Git & Github/basic/.git/
// shivamtestuser@Shivams-MacBook-Air basic % git config user.name "GokulRajpoot"
// shivamtestuser@Shivams-MacBook-Air basic % git config user.name "gokulrajpoot63@gmail.com"
// shivamtestuser@Shivams-MacBook-Air basic % git status
// On branch main

// No commits yet

// Untracked files:
//   (use "git add <file>..." to include in what will be committed)
//         F1.java
//         F2.java

// nothing added to commit but untracked files present (use "git add" to track)
// shivamtestuser@Shivams-MacBook-Air basic % git add .
// shivamtestuser@Shivams-MacBook-Air basic % git status
// On branch main

// No commits yet

// Changes to be committed:
//   (use "git rm --cached <file>..." to unstage)
//         new file:   F1.java
//         new file:   F2.java

// shivamtestuser@Shivams-MacBook-Air basic % git commit F1.java -m "F1.java is created in main"
// [main (root-commit) 7528841] F1.java is created in main
//  1 file changed, 5 insertions(+)
//  create mode 100644 F1.java
// shivamtestuser@Shivams-MacBook-Air basic % git status                                        
// On branch main
// Changes to be committed:
//   (use "git restore --staged <file>..." to unstage)
//         new file:   F2.java

// shivamtestuser@Shivams-MacBook-Air basic % git commit F2.java -m "F2.java is created in main"
// [main 8f5b42a] F2.java is created in main
//  1 file changed, 5 insertions(+)
//  create mode 100644 F2.java
// shivamtestuser@Shivams-MacBook-Air basic % git status                                        
// On branch main
// nothing to commit, working tree clean
// shivamtestuser@Shivams-MacBook-Air basic % git log
// commit 8f5b42aad72337cdf24b213ae9d1a7c6becd161a (HEAD -> main)
// Author: gokulrajpoot63@gmail.com <gokulrajpoot63@gmail.com>
// Date:   Fri Dec 18 13:14:07 2026 +0530

//     F2.java is created in main

// commit 75288413ffedb8880c99f5b81e14d5a38ff2804b
// Author: gokulrajpoot63@gmail.com <gokulrajpoot63@gmail.com>
// Date:   Fri Dec 18 13:12:53 2026 +0530
// :