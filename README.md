```
docker compose run --rm app kotlinc Main.kt -include-runtime -d todo.jar
docker compose run --rm app java -jar todo.jar
```

```
docker compose run --rm -it app bash
kotlinc Main.kt -include-runtime -d todo.jar && java -jar todo.jar
```
