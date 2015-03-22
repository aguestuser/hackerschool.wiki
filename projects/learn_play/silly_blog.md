# Notes from Making Silly Blog

* topics to learn:
  * form
  * aws deploy
  / [ec2](https://docs.aws.amazon.com/AWSEC2/latest/UserGuide/EC2_GetStarted.html)
  x db
  x templates
  x mocking: scalaMock v. mockito
  x tests (trickiest part: mocking db)
  x [scheduling futures](http://doc.akka.io/api/akka/2.2.1/#akka.pattern.package)

## Config

### Create DB

#### Resource Links
  * [download postgres](http://www.postgresql.org/download/)
  * [initialize local cb cluster](http://www.postgresql.org/docs/8.3/static/creating-cluster.html)
  * [creating role](http://www.postgresql.org/docs/9.3/static/sql-createrole.html)
  * [creating db](http://www.postgresql.org/docs/9.3/static/sql-createdatabase.html)
  * [creating table](http://www.postgresql.org/docs/9.0/static/sql-createtable.html)
  * [inserting](http://www.postgresql.org/docs/9.4/static/sql-insert.html)
  * [updating](http://www.postgresql.org/docs/9.4/static/sql-update.html)
  * [table evolutions in play](https://www.playframework.com/documentation/2.3.x/Evolutions)

#### Local Install of Postgres

* download and install postgres from link above
* initialize local db cluster as follows:
  * create new `postgres` unix user, give p/w
* create db location, ie:
    `mkdir /usr/local/pgsql/data`
  * make postgres the owner of db:
    `chown postgres /usr/local/pgsql/data`
  * init db as postgres:
    `su postgres`
    `initdb -D /usr/local/pgsql/data`
    * drop into cli w/ `psql -d postgres -U postgres`

#### Setup DB in Local Cluster

* example:
  * make role `admin`
  * make user `silly_admin` w/ role `admin`
  * made db owned by `silly_admin` (or anyone w/ role `admin`???)
  * to drop into psql:
    `psql -d $DB_NAME -U $USER_NAME`
  * useful psql commands:
    ```sql
    -- make new user (aka role)

    create role new_user with nosuperuser createdb createrole createuser login encrypted password '1234';
    -- list users
    \du
    -- list databases
    \l
    -- make new database
    create table friends (
      id bigserial unique primary key,
      name varchar not null,
      description text,
      points integer);
    -- list tables:
    \z
      /* =>
                                 Access privileges
      Schema |      Name      |   Type   | Access privil  | Column access privil
     --------+----------------+----------+----------------+---------------------
      public | friends        | table    |                |
      public | friends_id_seq | sequence |                |
     (2 rows)
    */
    -- add records
    insert into friends (name,description,points) values ('james', 'such a nice guy omg!', 100);
    insert into friends (name) values (guillaume)
    -- => INSERT 0 2
    select * from friends
    /* =>
     id |   name    |     description      | points
    ----+-----------+----------------------+--------
      1 | james     | such a nice guy omg! |    100
      2 | guillaume |                      |
    /*
    -- update
    update friends set description='taught me everything i know!' where name = 'guillaume';
    -- => UPDATE 1
    select * from friends;
    /*
    id |   name    |         description          | points
    ---+-----------+------------------------------+--------
     1 | james     | such a nice guy omg!         |    100
     2 | guillaume | taught me everything i know! |
    */
    ```


### Launch Local SQL Server

* using psql seems to do this
* otherwise (as user postgres) try: `postgres -D /usr/local/pgsql/data`
* see [guide](http://www.postgresql.org/docs/8.3/static/server-start.html)
* connect to it [like this](https://jdbc.postgresql.org/documentation/head/connect.html)

### Setup Project

* create project from
  * [activator](https://www.playframework.com/documentation/2.3.x/NewApplication)
  * [intellij](http://confluence.jetbrains.com/display/IntelliJIDEA/Play+Framework+2.0)
* open a [console](https://www.playframework.com/documentation/2.3.x/PlayConsole)
  * either
    * via activator: run `activator console` from project root
    * via intellij, run SBT (`^F5`) then run `console`
  * then:
    * call view methods: `views.html.index("hello world")`
    * run w/ live DB connection: `new play.core.StaticApplication(new java.io.File("."))`

### Credentials

* stored in config file: `app/conf/application.conf`
  * can alias to env variables with, eg:
    ` application.secret="${?APPLICATION_SECRET}"`
  * set environmental variable with:
    * `launchctl setenv MYPATH myvar`
    * [alt solution](http://jharitesh.blogspot.com/2014/03/accessing-environment-variable-in-play.html)
    * if you want, put in `./conf/credentials.conf`, BUT:
      * include that file in `.gitignore`
      * encrypt?
* set appplication secret
  * from play console: `play-generate-secret`
  * store sensitive info like this as environment variable with:
* store reference to DB username & pass (see above & below)


### DB Setup

* set db & driver






* stories


  * bPost model
  * bPost controller (use good architecture)
  * post route

  * env variables work for accessing db...
  * controller writes to DB
  * create post w/ POST to post controller
  * test !?

  * show/index views
  * create/delete views
  * use form to create post
  * test!
  * authentication?
