# Модуль 18 · Базы данных и SQL

JDK 21. Откройте проект в IntelliJ IDEA как Gradle-проект. Для запуска работают отдельные базы H2 в памяти.

## Easy

- [Вопросы по базам данных и разбор связи Employee–Car](src/main/java/easy/questions)

## Middle

- [SQL: схема, данные и семь запросов](src/main/resources/sql)
- [Создание схемы Employee–Car и вывод запросов через JDBC](src/main/java/middle/task/Main.java). Запуск: `./gradlew run`.
- Запросы к `Album` и `Artist` можно запустить на соответствующих таблицах Chinook.

## Hard

- [JDBC с try-with-resources](src/main/java/hard/task/Main.java). Запуск: `./gradlew hard`.
- [Почему ресурсы закрываются и при исключении](src/main/java/hard/questions)
