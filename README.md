# InternetShop: DDD + CQRS + Event Sourcing

Я выполнил это домашнее задание как демонстрационный проект интернет-магазина, где реализовал:
- доменную модель по DDD;
- разделение чтения и записи через CQRS;
- хранение изменений через Event Sourcing.

## Что я реализовал по заданию

1. Основные сущности:
- `Product` (`src/main/java/ru/synergy/db/internetshop/domain/product/Product.java`)
- `User` (`src/main/java/ru/synergy/db/internetshop/domain/customer/User.java`)

2. Агрегаты:
- `Cart` (`src/main/java/ru/synergy/db/internetshop/domain/cart/Cart.java`)
- `Customer` (`src/main/java/ru/synergy/db/internetshop/domain/customer/Customer.java`)
- `Order` (`src/main/java/ru/synergy/db/internetshop/domain/order/Order.java`)

3. Связи между сущностями и агрегатами:
- Корзина связана с конкретным клиентом (`cart.customerId`, `customer.cartId`).
- Товары в корзине связаны с конкретной корзиной (`CartItem` внутри `Cart`).

4. CQRS:
- Команды и обработчики:
  - `application/command/*`
- Запросы и проекции:
  - `application/query/*`
  - `application/query/projection/*`

5. Event Sourcing:
- Доменные события для `Product`, `Cart`, `Order`.
- In-memory event store:
  - `src/main/java/ru/synergy/db/internetshop/infrastructure/events/InMemoryEventStore.java`
- Восстановление состояния агрегатов из истории событий (`restore(...)`).

6. Демонстрация и проверка:
- Точка входа: `src/main/java/ru/synergy/db/internetshop/Main.java`
- Тесты:
  - `src/test/java/ru/synergy/db/internetshop/DomainModelTest.java`
  - `src/test/java/ru/synergy/db/internetshop/EventSourcingTest.java`
  - `src/test/java/ru/synergy/db/internetshop/CqrsIntegrationTest.java`

## Запуск

```bash
./gradlew test
./gradlew run
```

Для Windows PowerShell:

```powershell
.\gradlew.bat test
.\gradlew.bat run
```
