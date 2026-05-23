.DEFAULT_GOAL := run

MAVEN ?= mvn
MVN_FLAGS ?= -T 1C
GAME_MODULE := the-game
MAIN_CLASS := com.TheGame.Main
REACTOR := -pl $(GAME_MODULE) -am

.PHONY: help compile build run clean cleanrun package test install

help:
	@printf '%s\n' \
		'Kullanilabilir hedefler:' \
		'  make run       Degisen kaynaklari derleyip oyunu calistirir' \
		'  make clean     Derleme ciktilarini temizler' \
		'  make cleanrun  Once temizler, sonra derleyip oyunu calistirir' \
		'  make package   Degisen kaynaklari derleyip jar paketlerini olusturur' \
		'  make compile   Degisen kaynaklari derler' \
		'  make test      Testleri calistirir' \
		'  make install   Jar paketlerini yerel Maven deposuna kurar'

compile build:
	$(MAVEN) $(MVN_FLAGS) $(REACTOR) compile

run:
	$(MAVEN) $(MVN_FLAGS) $(REACTOR) compile exec:java -Dexec.mainClass=$(MAIN_CLASS)

clean:
	$(MAVEN) clean

cleanrun: clean run

package:
	$(MAVEN) $(MVN_FLAGS) $(REACTOR) package

test:
	$(MAVEN) $(MVN_FLAGS) $(REACTOR) test

install:
	$(MAVEN) $(MVN_FLAGS) $(REACTOR) install
