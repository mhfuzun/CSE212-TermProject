# CSE212-TermProject
Portakal Graphic Engine Mini Demo

## Modules

- `portakal-mini`: reusable Portakal Mini framework jar.
- `the-game`: demo/game application that imports `portakal-mini`.

```bash
mvn clean package
mvn -pl the-game -am package
```

```bash
mvn -f the-game/pom.xml exec:java
```

To use the framework from another Maven project after installing it locally:

```xml
<dependency>
    <groupId>com.portakalmini</groupId>
    <artifactId>portakal-mini</artifactId>
    <version>1.0-SNAPSHOT</version>
</dependency>
```

```bash
mvn install
```


## Sprite Editor:
```bash
sudo apt update
sudo apt install gimp
```

```bash
gimp asset.png
```
