# Mary On Git

## Takeaways

... fill this in ...

## Session log

```
~/code/gitlet (master) > cd /tmp
/tmp > mkdir alpha
mkdir: alpha: File exists
/tmp > mkdir alpha
mkdir: alpha: File exists
/tmp > rm -r alpha/
override r--r--r--  maryrosecook/wheel for alpha//.git/objects/23/4496b1caf2c7682b8441f9b866a7e2420d9748? ^C
/tmp > rm -rf alpha/
/tmp > rm -rf beta
/tmp > clear
/tmp > mkdir alpha
/tmp > cd alpha
/tmp/alpha > git init
Initialized empty Git repository in /private/tmp/alpha/.git/
/tmp/alpha (master) > ls
/tmp/alpha (master) > ls .git
total 24
-rw-r--r--   1 maryrosecook  wheel   23 22 Jan 11:05 HEAD
-rwxr--r--   1 maryrosecook  wheel  137 22 Jan 11:05 config
-rw-r--r--   1 maryrosecook  wheel   73 22 Jan 11:05 description
drwxr-xr-x  11 maryrosecook  wheel  374 22 Jan 11:05 hooks
drwxr-xr-x   3 maryrosecook  wheel  102 22 Jan 11:05 info
drwxr-xr-x   4 maryrosecook  wheel  136 22 Jan 11:05 objects
drwxr-xr-x   4 maryrosecook  wheel  136 22 Jan 11:05 refs
/tmp/alpha (master) > echo first > number.txt
/tmp/alpha (master) > cat number.txt
first
/tmp/alpha (master) > clear
/tmp/alpha (master) > git add number.txt
/tmp/alpha (master) > git commit -m first
[master (root-commit) d914624] first
 1 file changed, 1 insertion(+)
 create mode 100644 number.txt
/tmp/alpha (master) > ls .git/objects/
total 0
drwxr-xr-x  3 maryrosecook  wheel  102 22 Jan 11:06 9c
drwxr-xr-x  3 maryrosecook  wheel  102 22 Jan 11:10 d9
drwxr-xr-x  3 maryrosecook  wheel  102 22 Jan 11:10 f5
drwxr-xr-x  2 maryrosecook  wheel   68 22 Jan 11:05 info
drwxr-xr-x  2 maryrosecook  wheel   68 22 Jan 11:05 pack
/tmp/alpha (master) > cat .git/objects/9c/59e24b8393179a5d712de4f990178df5734d99
xK??OR0cH?,*.?(/tmp/alpha (master) >
/tmp/alpha (master) > git cat-file -p 9c59e24b8393179a5d712de4f990178df5734d99 first
/tmp/alpha (master) > git cat-file -p d9146240bcf44ababc8a3aa39d4a114ea0bd6a08 tree f562033fcdfbd9ff858fda9cb979ec869aedaa6c
author Mary Rose Cook <maryrosecook@maryrosecook.com> 1421943058 -0500
committer Mary Rose Cook <maryrosecook@maryrosecook.com> 1421943058 -0500

first
/tmp/alpha (master) > git cat-file -p f562033fcdfbd9ff858fda9cb979ec869aedaa6c
100644 blob 9c59e24b8393179a5d712de4f990178df5734d99    number.txt
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) > clear
/tmp/alpha (master) > echo second > number.txt
/tmp/alpha (master) > git add number.txt
/tmp/alpha (master) > cat number.txt
second
/tmp/alpha (master) > git commit -m second
[master 27222a8] second
 1 file changed, 1 insertion(+), 1 deletion(-)
/tmp/alpha (master) > ls .git/objects/
total 0
drwxr-xr-x  3 maryrosecook  wheel  102 22 Jan 11:22 27
drwxr-xr-x  3 maryrosecook  wheel  102 22 Jan 11:06 9c
drwxr-xr-x  3 maryrosecook  wheel  102 22 Jan 11:10 d9
drwxr-xr-x  3 maryrosecook  wheel  102 22 Jan 11:20 e0
drwxr-xr-x  3 maryrosecook  wheel  102 22 Jan 11:22 e2
drwxr-xr-x  3 maryrosecook  wheel  102 22 Jan 11:10 f5
drwxr-xr-x  2 maryrosecook  wheel   68 22 Jan 11:05 info
drwxr-xr-x  2 maryrosecook  wheel   68 22 Jan 11:05 pack
/tmp/alpha (master) > git cat-file -p 27222a86f3dc21cdd45bd3d737079087bb64f492
tree e278e95c756c61d67d6825feafd03bbc7377f300
parent d9146240bcf44ababc8a3aa39d4a114ea0bd6a08
author Mary Rose Cook <maryrosecook@maryrosecook.com> 1421943761 -0500
committer Mary Rose Cook <maryrosecook@maryrosecook.com> 1421943761 -0500

second
/tmp/alpha (master) > cat .git/HEAD
ref: refs/heads/master
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) > ls .git/refs/
total 0
drwxr-xr-x  3 maryrosecook  wheel  102 22 Jan 11:22 heads
drwxr-xr-x  2 maryrosecook  wheel   68 22 Jan 11:05 tags
/tmp/alpha (master) > ls .git/refs/heads/
total 8
-rw-r--r--  1 maryrosecook  wheel  41 22 Jan 11:22 master
/tmp/alpha (master) > cat .git/refs/heads/master
27222a86f3dc21cdd45bd3d737079087bb64f492
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) > git cat-file -p 27222a86f3dc21cdd45bd3d737079087bb64f492
tree e278e95c756c61d67d6825feafd03bbc7377f300
parent d9146240bcf44ababc8a3aa39d4a114ea0bd6a08
author Mary Rose Cook <maryrosecook@maryrosecook.com> 1421943761 -0500
committer Mary Rose Cook <maryrosecook@maryrosecook.com> 1421943761 -0500

second
/tmp/alpha (master) > cat .git/HEAD
ref: refs/heads/master
/tmp/alpha (master) > git branch other
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) > ls .git/refs/heads/
total 16
-rw-r--r--  1 maryrosecook  wheel  41 22 Jan 11:22 master
-rw-r--r--  1 maryrosecook  wheel  41 22 Jan 11:37 other
/tmp/alpha (master) > cat .git/refs/heads/other
27222a86f3dc21cdd45bd3d737079087bb64f492
/tmp/alpha (master) > echo third > number.txt
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) > git add number.txt
/tmp/alpha (master) > git commit -m third
[master 02f33ef] third
 1 file changed, 1 insertion(+), 1 deletion(-)
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) > cat .git/HEAD
ref: refs/heads/master
/tmp/alpha (master) > cat .git/refs/heads/master
02f33ef8adbed7114f6ed676e07d375bda7e7437
/tmp/alpha (master) > cat .git/refs/heads/other
27222a86f3dc21cdd45bd3d737079087bb64f492
/tmp/alpha (master) > git checkout other
Switched to branch 'other'
/tmp/alpha (other) > cat .git/HEAD
ref: refs/heads/other
/tmp/alpha (other) > cat number.txt
second
/tmp/alpha (other) > git rev-parse
/tmp/alpha (other) > git rev-parse --objects
--objects
/tmp/alpha (other) > git ls-parse --objects
git: 'ls-parse' is not a git command. See 'git --help'.

Did you mean this?
        rev-parse
/tmp/alpha (other) > git rev-parse --objects --all
--objects
02f33ef8adbed7114f6ed676e07d375bda7e7437
27222a86f3dc21cdd45bd3d737079087bb64f492
/tmp/alpha (other) > cat .git/index
DIRCT?T??{??????l?4???z87?8N???
number.txtTREE1 0
?x?\ula?}h%???;?sw?z? ????c?Mv???A?/tmp/alpha (other) >
/tmp/alpha (other) >
/tmp/alpha (other) >
/tmp/alpha (other) > cat .git/refs/heads/other
27222a86f3dc21cdd45bd3d737079087bb64f492
/tmp/alpha (other) > git checkout 27222a86f3dc21cdd45bd3d737079087bb64f492
Note: checking out '27222a86f3dc21cdd45bd3d737079087bb64f492'.

You are in 'detached HEAD' state. You can look around, make experimental
changes and commit them, and you can discard any commits you make in this
state without impacting any branches by performing another checkout.

If you want to create a new branch to retain commits you create, you may
do so (now or later) by using -b with the checkout command again. Example:

  git checkout -b new_branch_name

HEAD is now at 27222a8... second
/tmp/alpha ((27222a8...)) >
/tmp/alpha ((27222a8...)) >
/tmp/alpha ((27222a8...)) >
/tmp/alpha ((27222a8...)) >
/tmp/alpha ((27222a8...)) > cat .git/HEAD
27222a86f3dc21cdd45bd3d737079087bb64f492
/tmp/alpha ((27222a8...)) > git cat-file -p 27222a86f3dc21cdd45bd3d737079087bb64f492tree e278e95c756c61d67d6825feafd03bbc7377f300
parent d9146240bcf44ababc8a3aa39d4a114ea0bd6a08
author Mary Rose Cook <maryrosecook@maryrosecook.com> 1421943761 -0500
committer Mary Rose Cook <maryrosecook@maryrosecook.com> 1421943761 -0500

second
/tmp/alpha ((27222a8...)) > echo fourth > number.txt
/tmp/alpha ((27222a8...)) > git add number.txt
=/tmp/alpha ((27222a8...)) > git commit -m fourth
[detached HEAD 2239627] fourth
 1 file changed, 1 insertion(+), 1 deletion(-)
/tmp/alpha ((2239627...)) > cat .git/HEAD 22396272cbb076690f3665c03ffd4436e3a8a510
/tmp/alpha ((2239627...)) > git cat-file -p 22396272cbb076690f3665c03ffd4436e3a8a510tree 757be0b9d904bae764d77036a7c340a04ba4daf6
parent 27222a86f3dc21cdd45bd3d737079087bb64f492
author Mary Rose Cook <maryrosecook@maryrosecook.com> 1421945098 -0500
committer Mary Rose Cook <maryrosecook@maryrosecook.com> 1421945098 -0500

fourth
/tmp/alpha ((2239627...)) > gl
* 2239627 (HEAD) fourth
* 27222a8 (other) second
* d914624 first
/tmp/alpha ((2239627...)) > git branch rescue
/tmp/alpha ((2239627...)) > gl
* 2239627 (HEAD, rescue) fourth
* 27222a8 (other) second
* d914624 first
/tmp/alpha ((2239627...)) > git checkout rescue
Switched to branch 'rescue'
/tmp/alpha (rescue) > gl
* 2239627 (HEAD, rescue) fourth
* 27222a8 (other) second
* d914624 first
/tmp/alpha (rescue) > cat .git/HEAD
ref: refs/heads/rescue
/tmp/alpha (rescue) > git checkout other
Switched to branch 'other'
/tmp/alpha (other) > git merge rescue
Updating 27222a8..2239627
Fast-forward
 number.txt | 2 +-
 1 file changed, 1 insertion(+), 1 deletion(-)
/tmp/alpha (other) > gl
* 2239627 (HEAD, rescue, other) fourth
* 27222a8 second
* d914624 first
/tmp/alpha (other) > git merge 2239627
Already up-to-date.
/tmp/alpha (other) > git reflog
2239627 HEAD@{0}: merge rescue: Fast-forward
27222a8 HEAD@{1}: checkout: moving from rescue to other
2239627 HEAD@{2}: checkout: moving from 22396272cbb076690f3665c03ffd4436e3a8a510 to rescue
2239627 HEAD@{3}: commit: fourth
27222a8 HEAD@{4}: checkout: moving from other to 27222a86f3dc21cdd45bd3d737079087bb64f492
27222a8 HEAD@{5}: checkout: moving from master to other
02f33ef HEAD@{6}: commit: third
27222a8 HEAD@{7}: commit: second
d914624 HEAD@{8}: commit (initial): first
/tmp/alpha (other) > cd ..
/tmp > rm -rf alpha
/tmp > mkdir alpha
/tmp > cd alpha/
/tmp/alpha >
/tmp/alpha > echo first > number.txt
/tmp/alpha > git add number.txt
fatal: Not a git repository (or any of the parent directories): .git
/tmp/alpha > git init
Initialized empty Git repository in /private/tmp/alpha/.git/
/tmp/alpha (master) > git add number.txt
/tmp/alpha (master) > git commit -m first
[master (root-commit) 99b9f31] first
 1 file changed, 1 insertion(+)
 create mode 100644 number.txt
/tmp/alpha (master) > cd ..
/tmp > git clone alpha beta
Cloning into 'beta'...
done.
/tmp > cd beta/
/tmp/beta (master) > cat .git/HEAD
ref: refs/heads/master
/tmp/beta (master) > cat .git/refs/heads/master
99b9f31edaa08c99512da6173bcb5843618175e1
/tmp/beta (master) > git cat-file -p 99b9f31edaa08c99512da6173bcb5843618175e1
tree f562033fcdfbd9ff858fda9cb979ec869aedaa6c
author Mary Rose Cook <maryrosecook@maryrosecook.com> 1421945415 -0500
committer Mary Rose Cook <maryrosecook@maryrosecook.com> 1421945415 -0500

first
/tmp/beta (master) > echo second > number.txt
/tmp/beta (master) > git add number.txt
/tmp/beta (master) > git commit -m second
[master 2abc64b] second
 1 file changed, 1 insertion(+), 1 deletion(-)
/tmp/beta (master) > cat .git/config
[core]
        repositoryformatversion = 0
        filemode = true
        bare = false
        logallrefupdates = true
        ignorecase = true
        precomposeunicode = true
[remote "origin"]
        url = /tmp/alpha
        fetch = +refs/heads/*:refs/remotes/origin/*
[branch "master"]
        remote = origin
        merge = refs/heads/master
/tmp/beta (master) > git push origin master
Counting objects: 3, done.
Writing objects: 100% (3/3), 251 bytes | 0 bytes/s, done.
Total 3 (delta 0), reused 0 (delta 0)
remote: error: refusing to update checked out branch: refs/heads/master
remote: error: By default, updating the current branch in a non-bare repository
remote: error: is denied, because it will make the index and work tree inconsistent
remote: error: with what you pushed, and will require 'git reset --hard' to match
remote: error: the work tree to HEAD.
remote: error:
remote: error: You can set 'receive.denyCurrentBranch' configuration variable to
remote: error: 'ignore' or 'warn' in the remote repository to allow pushing into
remote: error: its current branch; however, this is not recommended unless you
remote: error: arranged to update its work tree to match what you pushed in some
remote: error: other way.
remote: error:
remote: error: To squelch this message and still keep the default behaviour, set
remote: error: 'receive.denyCurrentBranch' configuration variable to 'refuse'.
To /tmp/alpha
 ! [remote rejected] master -> master (branch is currently checked out)
error: failed to push some refs to '/tmp/alpha'
/tmp/beta (master) > cd ..
/tmp > git clone alpha theta --bare
Cloning into bare repository 'theta'...
done.
/tmp > cd theta/
/tmp/theta (BARE:master) > ls
total 32
-rw-r--r--   1 maryrosecook  wheel   23 22 Jan 11:54 HEAD
-rwxr--r--   1 maryrosecook  wheel  147 22 Jan 11:54 config
-rw-r--r--   1 maryrosecook  wheel   73 22 Jan 11:54 description
drwxr-xr-x  11 maryrosecook  wheel  374 22 Jan 11:54 hooks
drwxr-xr-x   3 maryrosecook  wheel  102 22 Jan 11:54 info
drwxr-xr-x  10 maryrosecook  wheel  340 22 Jan 11:54 objects
-rw-r--r--   1 maryrosecook  wheel   98 22 Jan 11:54 packed-refs
drwxr-xr-x   4 maryrosecook  wheel  136 22 Jan 11:54 refs
/tmp/theta (BARE:master) > cd ..
/tmp > cd beta/
/tmp/beta (master) > gl
* 2abc64b (HEAD, master) second
* 99b9f31 (origin/master, origin/HEAD) first
/tmp/beta (master) > git remote add theta ../theta/
/tmp/beta (master) > git push theta master
Counting objects: 3, done.
Writing objects: 100% (3/3), 251 bytes | 0 bytes/s, done.
Total 3 (delta 0), reused 0 (delta 0)
To ../theta/
   99b9f31..2abc64b  master -> master
/tmp/beta (master) > cd ..
/tmp > rm -rf theta/
/tmp > cd beta/
/tmp/beta (master) > git push origin master
Counting objects: 3, done.
Writing objects: 100% (3/3), 251 bytes | 0 bytes/s, done.
Total 3 (delta 0), reused 0 (delta 0)
remote: error: refusing to update checked out branch: refs/heads/master
remote: error: By default, updating the current branch in a non-bare repository
remote: error: is denied, because it will make the index and work tree inconsistent
remote: error: with what you pushed, and will require 'git reset --hard' to match
remote: error: the work tree to HEAD.
remote: error:
remote: error: You can set 'receive.denyCurrentBranch' configuration variable to
remote: error: 'ignore' or 'warn' in the remote repository to allow pushing into
remote: error: its current branch; however, this is not recommended unless you
remote: error: arranged to update its work tree to match what you pushed in some
remote: error: other way.
remote: error:
remote: error: To squelch this message and still keep the default behaviour, set
remote: error: 'receive.denyCurrentBranch' configuration variable to 'refuse'.
To /tmp/alpha
 ! [remote rejected] master -> master (branch is currently checked out)
error: failed to push some refs to '/tmp/alpha'
/tmp/beta (master) > git branch other
/tmp/beta (master) > git checkout other
Switched to branch 'other'
/tmp/beta (other) > git push origin other
Counting objects: 3, done.
Writing objects: 100% (3/3), 251 bytes | 0 bytes/s, done.
Total 3 (delta 0), reused 0 (delta 0)
To /tmp/alpha
 * [new branch]      other -> other
/tmp/beta (other) > cd ..
/tmp > cd alpha
/tmp/alpha (master) > cat .git/refs/heads/other
2abc64bc418688ff4dc8fa14bc0125340a856b8c
/tmp/alpha (master) > git cat-file -p 2abc64bc418688ff4dc8fa14bc0125340a856b8c
tree e278e95c756c61d67d6825feafd03bbc7377f300
parent 99b9f31edaa08c99512da6173bcb5843618175e1
author Mary Rose Cook <maryrosecook@maryrosecook.com> 1421945510 -0500
committer Mary Rose Cook <maryrosecook@maryrosecook.com> 1421945510 -0500

second
/tmp/alpha (master) > cd ..
/tmp > cd beta
/tmp/beta (other) > echo third > number.txt
/tmp/beta (other) > git add third
fatal: pathspec 'third' did not match any files
/tmp/beta (other) > git add number.txt
/tmp/beta (other) > git commit -m third
[other f0e047c] third
 1 file changed, 1 insertion(+), 1 deletion(-)
/tmp/beta (other) > cd ..
/tmp > cd alpha/
/tmp/alpha (master) > git remote add beta ../beta/
/tmp/alpha (master) > git fetch beta master
From ../beta
 * branch            master     -> FETCH_HEAD
 * [new branch]      master     -> beta/master
/tmp/alpha (master) > tree .git/refs/
.git/refs/
├── heads
│   ├── master
│   └── other
├── remotes
│   └── beta
│       └── master
└── tags

4 directories, 3 files
/tmp/alpha (master) > cat .git/refs/remotes/beta/master
2abc64bc418688ff4dc8fa14bc0125340a856b8c
/tmp/alpha (master) > git cat-file -p 2abc64bc418688ff4dc8fa14bc0125340a856b8c
tree e278e95c756c61d67d6825feafd03bbc7377f300
parent 99b9f31edaa08c99512da6173bcb5843618175e1
author Mary Rose Cook <maryrosecook@maryrosecook.com> 1421945510 -0500
committer Mary Rose Cook <maryrosecook@maryrosecook.com> 1421945510 -0500

second
/tmp/alpha (master) > cd ..
/tmp > cd beta/
/tmp/beta (other) > gl
* f0e047c (HEAD, other) third
* 2abc64b (theta/master, origin/other, master) second
* 99b9f31 (origin/master, origin/HEAD) first
/tmp/beta (other) > git checkout master
Switched to branch 'master'
Your branch is ahead of 'origin/master' by 1 commit.
  (use "git push" to publish your local commits)
/tmp/beta (master) > git merge other
Updating 2abc64b..f0e047c
Fast-forward
 number.txt | 2 +-
 1 file changed, 1 insertion(+), 1 deletion(-)
/tmp/beta (master) > gl
* f0e047c (HEAD, other, master) third
* 2abc64b (theta/master, origin/other) second
* 99b9f31 (origin/master, origin/HEAD) first
/tmp/beta (master) > cd ../alpha/
/tmp/alpha (master) > git fetch beta master
remote: Counting objects: 3, done.
remote: Total 3 (delta 0), reused 0 (delta 0)
Unpacking objects: 100% (3/3), done.
From ../beta
 * branch            master     -> FETCH_HEAD
   2abc64b..f0e047c  master     -> beta/master
/tmp/alpha (master) > cat .git/refs/remotes/beta/master
f0e047cd53cfc8f6b48286bf0bccfdf773274694
/tmp/alpha (master) > git cat-file -p f0e047cd53cfc8f6b48286bf0bccfdf773274694
tree d9483b19c0499589217cb5b00555b1770f8d635d
parent 2abc64bc418688ff4dc8fa14bc0125340a856b8c
author Mary Rose Cook <maryrosecook@maryrosecook.com> 1421945856 -0500
committer Mary Rose Cook <maryrosecook@maryrosecook.com> 1421945856 -0500

third
/tmp/alpha (master) > cat .git/refs/heads/master
99b9f31edaa08c99512da6173bcb5843618175e1
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) > 99b9f31edaa08c99512da6173bcb5843618175e1
bash: 99b9f31edaa08c99512da6173bcb5843618175e1: command not found
/tmp/alpha (master) > git cat-file -p 99b9f31edaa08c99512da6173bcb5843618175e1
tree f562033fcdfbd9ff858fda9cb979ec869aedaa6c
author Mary Rose Cook <maryrosecook@maryrosecook.com> 1421945415 -0500
committer Mary Rose Cook <maryrosecook@maryrosecook.com> 1421945415 -0500

first
/tmp/alpha (master) > gl
* 99b9f31 (HEAD, master) first
/tmp/alpha (master) > cat .git/FETCH_HEAD
f0e047cd53cfc8f6b48286bf0bccfdf773274694                branch 'master' of ../beta
/tmp/alpha (master) > git merge FETCH_HEAD
Updating 99b9f31..f0e047c
Fast-forward
 number.txt | 2 +-
 1 file changed, 1 insertion(+), 1 deletion(-)
/tmp/alpha (master) > gl
* f0e047c (HEAD, beta/master, master) third
* 2abc64b (other) second
* 99b9f31 first
/tmp/alpha (master) > cd ..
/tmp > cd beta
/tmp/beta (master) > gl
* f0e047c (HEAD, other, master) third
* 2abc64b (theta/master, origin/other) second
* 99b9f31 (origin/master, origin/HEAD) first
/tmp/beta (master) > cd ../alpha/
/tmp/alpha (master) > git fetch beta
From ../beta
 * [new branch]      other      -> beta/other
/tmp/alpha (master) > cat .git/FETCH_HEAD
f0e047cd53cfc8f6b48286bf0bccfdf773274694        not-for-merge   branch 'master' of ../beta
f0e047cd53cfc8f6b48286bf0bccfdf773274694        not-for-merge   branch 'other' of ../beta
/tmp/alpha (master) > git merge FETCH_HEAD
Already up-to-date.
/tmp/alpha (master) > git fetch beta master
From ../beta
 * branch            master     -> FETCH_HEAD
/tmp/alpha (master) > cat .git/FETCH_HEAD
f0e047cd53cfc8f6b48286bf0bccfdf773274694                branch 'master' of ../beta
/tmp/alpha (master) > tree .git/refs/
.git/refs/
├── heads
│   ├── master
│   └── other
├── remotes
│   └── beta
│       ├── master
│       └── other
└── tags

4 directories, 4 files
/tmp/alpha (master) > git checkout beta/other
Note: checking out 'beta/other'.

You are in 'detached HEAD' state. You can look around, make experimental
changes and commit them, and you can discard any commits you make in this
state without impacting any branches by performing another checkout.

If you want to create a new branch to retain commits you create, you may
do so (now or later) by using -b with the checkout command again. Example:

  git checkout -b new_branch_name

HEAD is now at f0e047c... third
/tmp/alpha ((f0e047c...)) > gl
* f0e047c (HEAD, beta/other, beta/master, master) third
* 2abc64b (other) second
* 99b9f31 first
/tmp/alpha ((f0e047c...)) > git checkout samer
error: pathspec 'samer' did not match any file(s) known to git.
/tmp/alpha ((f0e047c...)) > git checkout master
Switched to branch 'master'
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
/tmp/alpha (master) >
```
