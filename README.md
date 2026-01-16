# Werkgroep Computerhuis Oost - portaal

## Configuration

The needed environment variables in docker:

```env
DATABASE_HOST="localhost"
DATABASE_NAME="placeholder"
DATABASE_USERNAME="placeholder"
DATABASE_PASSWORD="placeholder"
KEY_STORE_DATA="something"
KEY_STORE_PASSWORD="something"
```

## Build docker image

```shell
mvn clean package spring-boot:build-image
```

Export image via podman:

```shell
podman save -o computerhuis-portaal.tar org.codeberg.computerhuis:portaal:1.0.0-SNAPSHOT
docker save -o computerhuis-portaal.tar portaal:1.0.0-SNAPSHOT
```
