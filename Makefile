run:
	mvn clean package
	mvn install
	mvn -f the-game exec:java