# Модуль 18 · Базы данных и SQL

JDK 21. Откройте проект в IntelliJ IDEA как Gradle-проект.

- `./gradlew run` создаёт учебные таблицы H2, наполняет их примерами и выводит результаты SQL-запросов.
- `./gradlew hard` запускает отдельный пример JDBC с try-with-resources.
- `src/main/resources/sql` содержит схему, данные и семь запросов. Запросы к Album и Artist можно выполнять на соответствующих таблицах Chinook.
- `src/main/java/easy/questions` и `src/main/java/hard/questions` содержат ответы на вопросы.

Для проверки используются отдельные базы H2 в памяти процесса.
