# 🚀 RabbitJavaEasyum - Инструкция по запуску и описание проекта

---

## 📋 Краткое описание проекта

Микросервисное приложение для верификации клиентов с использованием **Spring Boot**, **RabbitMQ** и **H2 Database**.

### Что было реализовано по ТЗ:

1. **Добавлен промежуточный сервис** `namedService` между `mainService` и `approvalService`
2. **Обогащение клиента**: `namedService` добавляет префикс `ENRICHED_` к имени клиента
3. **Маршрутизация**:
    - `mainService` → `namedService` (обогащение) → `approvalService` (проверка)
    - Обратно: `approvalService` → `namedService` (логирование) → `mainService`
4. **Dead Letter Queue (DLQ)**:
    - Отклоненные клиенты (`REJECTED`) отправляются в DLQ
    - `mainService` переотправляет их в `namedService` для повторной обработки
    - Повторные попытки продолжаются до получения статуса `VERIFIED`
5. **Управление БД**: при получении `REJECTED` клиент удаляется, при `VERIFIED` - сохраняется

---

## 🛠️ Требования

- **Java 17+** (рекомендуется Java 22)
- **Docker** и **Docker Compose**
- **Gradle** (или использование встроенного `gradlew`)

---

## 🚀 Запуск проекта

### 1️⃣ Установка переменных окружения (для Java 22)

```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-22"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
java -version  # Проверка версии
```

### 2️⃣ Сборка проекта
```powershell
.\gradlew clean assemble -x test --stacktrace
```

### 3️⃣ Остановка старых контейнеров (если запущены)
```powershell
docker-compose down
```

### 4️⃣ Пересборка Docker образов
```powershell
docker-compose build --no-cache
```

### 5️⃣ Запуск всех сервисов
```powershell
docker-compose up
```

---

## 📊 Проверка работы

### Веб-интерфейс:

* Service: http://localhost:8080
* Список клиентов: http://localhost:8080/
* Создание клиента: http://localhost:8080/client/create

### RabbitMQ Management:

* URL: http://localhost:15672
* Логин / Пароль: guest / guest

### Логи сервисов:

```powershell
# Логи всех сервисов
docker-compose logs

# Логи конкретного сервиса
docker-compose logs main-service
docker-compose logs named-service
docker-compose logs approval-service

# Логи в реальном времени
docker-compose logs -f
```

---

## 📝 Дополнительная информация

* **База данных:** H2 in-memory (данные не сохраняются между перезапусками)

* **Статусы клиентов:** IN_PROGRESS → VERIFIED или REJECTED

* **Очереди RabbitMQ:**
    * client.named.in - от mainService к namedService
    * client.named.out - от namedService к mainService
    * client.approval - от namedService к approvalService
    * client.result - финальный результат
    * client.dlq - Dead Letter Queue

---

## 📞 Контакты

