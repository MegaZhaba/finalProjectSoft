Spring Boot REST API для управления пользователями с ролевой моделью доступа и системой безопасности.
Проект реализует регистрацию, авторизацию, смену пароля, редактирование профиля, создание пользователей администратором, блокировку и удаление пользователей, а также распределение доступа по ролям.

Технологии

Backend: Java Spring Boot
Безопасность: Spring Security
ORM: Spring Data JPA (Hibernate)
База данных: PostgreSQL / MySQL (настраивается)
Контейнеризация: Docker, Docker Compose
Тестирование API: Postman
Контроль версий: Git, GitHub

Архитектура проекта

Проект построен по классической многоуровневой архитектуре:

Controller → Service → Repository → Database

Controllers отвечают за обработку HTTP-запросов и возврат ответов клиенту.
Services содержат бизнес-логику приложения.
Repositories реализуют доступ к базе данных с использованием Spring Data JPA.

Основные сущности:
User — пользователь системы, реализует UserDetails
Permission — роль пользователя, реализует GrantedAuthority

Связь между User и Permission реализована как Many-to-Many через таблицу users_permissions, что позволяет назначать пользователю несколько ролей.

Запуск проекта

Клонирование репозитория

git clone https://github.com/MegaZhaba/finalProjectSoft.git

cd finalProjectSoft

Настройка базы данных

В application.properties или application.yml необходимо указать параметры подключения к БД:

spring.datasource.url=jdbc:postgresql://localhost:5432/your_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update

Сборка проекта

Если используется Maven:

mvn clean package -DskipTests

Если используется Gradle:

./gradlew clean bootJar

Запуск приложения

java -jar build/libs/*.jar

Приложение будет доступно по адресу:
http://localhost:8080

Docker

Проект поддерживает запуск через Docker.

Для сборки и запуска контейнеров выполните:

docker compose up --build

Для остановки:

docker compose down

Для просмотра логов:

docker compose logs -f

Миграции базы данных

В проекте используется автоматическое обновление схемы базы данных через Hibernate (spring.jpa.hibernate.ddl-auto=update).
При запуске приложения таблицы создаются автоматически.
При необходимости проект может быть расширен с использованием Flyway или Liquibase.

API эндпоинты

Аутентификация:
POST /api/auth/register — регистрация пользователя
POST /api/auth/login — авторизация пользователя

Пользователь:
GET /api/users/me — информация о текущем пользователе
PUT /api/users/me — обновление профиля
POST /api/users/me/password — смена пароля

Администратор:
POST /api/admin/users — создание пользователя администратором
PATCH /api/admin/users/{id}/block — блокировка пользователя
PATCH /api/admin/users/{id}/unblock — разблокировка пользователя
PUT /api/admin/users/{id}/roles — назначение ролей
DELETE /api/admin/users/{id} — удаление пользователя

Менеджер:
GET /api/manager/dashboard — доступ только для ROLE_MANAGER

Ролевая модель

ROLE_USER — базовый пользователь
ROLE_MANAGER — доступ к менеджерским функциям
ROLE_ADMIN — полный доступ к управлению пользователями

Доступ к API ограничен с использованием аннотаций @PreAuthorize.

Postman

Для тестирования API используется Postman.
Запросы выполняются с использованием Basic Authentication.

Пример авторизации:
Authorization: Basic base64(email:password)

Postman-коллекция содержит запросы:
регистрация пользователя
авторизация
получение текущего пользователя
смена пароля
обновление профиля
создание пользователя администратором
блокировка и разблокировка
проверка доступа по ролям

О проекте

Проект реализован с соблюдением принципов REST, разделения ответственности и безопасности.
Код организован по слоям, что упрощает поддержку и расширение системы.
Проект готов к демонстрации и защите, а также может быть использован как основа для реального backend-приложения.

Контакты

Автор: Ислам Узаков
Проект: FinalProjectSoft
GitHub: https://github.com/MegaZhaba/finalProjectSoft
