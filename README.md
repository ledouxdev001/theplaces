# HOGO Places Server

 ## Development
 HOGO Places Server is written in Java 17.
 
 ### Tools
 You may, or may not, depending on your current setup, need the following tools:
 * OpenJDK 17
 * Docker (CE for Linux, Docker Desktop on MacOS or Windows usually)
 * docker-compose
 ### Running locally
 The best way to run locally is to use docker-compose. The provided docker-compose file automatically provisions
 most resources for you, but you will still need to do a few things.  The process is as follows:

 #### Build the services
 You can build services...
 ```bash
 # gradle wrapper command here.
 ./gradlew build or gradlew.bat build (for windows)
 ```

#### Create volumes
 ```bash
 # run these commands to create volumes
 docker volume create pgdata
 docker volume create pgadmindata
 docker volume create rabbitmqdata
 docker volume create rabbitmqlog
 ```

docker network create hogoplaces_network

#### Start the services
 ```bash
 # launch the services in the background (-d option for detach).
 docker-compose up -d
 ```

 #### Check out the result
 Once the startup process completes, you can verify everything is working (or start debugging) with commands
 like these.
 ```bash
 # see what's running in docker-compose
 docker-compose ps
 # tail/follow (-f) logs for all logs (lots of output), with timestamps (-t)
 docker-compose logs -t -f
 # tail/follow (-f) for a single service with timestamps (-t)
 docker-compose logs -t -f hogoplaces-svrc-database
 ```

#### Database update
At root of the project run :

- Update database
 ```bash
docker run  --rm --network=${NETWORK_GATEWAY} \
        -v ${DATABASE_CHANGELOG_BASE_DIR}:/liquibase/changelog liquibase/liquibase \
        --classpath=/liquibase/changelog \
        --url="jdbc:postgresql://${DATABASE_HOST_NAME}:${DATABASE_PORT}/${DATABASE_NAME}"  \
        --changeLogFile=changelog-master.xml \
        --username=${DATABASE_USERNAME} \
        --password=${DATABASE_PASSWORD} update 
 ```

- Empty the database
```bash
docker run  --rm --network=${NETWORK_GATEWAY} liquibase/liquibase \
        --url="jdbc:postgresql://${DATABASE_HOST_NAME}:${DATABASE_PORT}/${DATABASE_NAME}"  \
        --username=${DATABASE_USERNAME} \
        --password=${DATABASE_PASSWORD} drop-all     
 ```