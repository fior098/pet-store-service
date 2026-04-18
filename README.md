````markdown
# PetStore — микросервис для зоомагазина

Backend-система для зоомагазина на микросервисной архитектуре.  
Разработана под реальную задачу заказчика.

---

## Стек

- **Node.js + TypeScript**
- **PostgreSQL** (владельцы) + **MongoDB** (питомцы)
- **REST API**
- **Docker + Docker Compose**

---

## Архитектура

Client → Gateway - Pets Service   (MongoDB)
                   Owners Service (PostgreSQL)


Сервисы:
- `gateway` — единая точка входа, маршрутизация запросов
- `pets-service` — управление питомцами
- `owners-service` — управление владельцами

---

## Асинхронность

Сервис построен на **асинхронной обработке запросов** через `async/await` и неблокирующий I/O Node.js.

**Что это даёт:**
- Gateway не блокируется при долгих запросах к БД
- Параллельные запросы выполняются через `Promise.all` — время ответа равно самому долгому запросу, а не их сумме
- Сервисы работают независимо — падение одного не роняет систему

typescript
// Параллельные запросы вместо последовательных
const [pet, owner] = await Promise.all([
  petsService.getById(id),
  ownersService.getByPetId(id)
]);


## Запуск
bash
git clone https://github.com/fior098/pet-store-service
cd pet-store-service
docker-compose up --build
```

Сервис будет доступен на `http://localhost:3000`


## API

GET    /api/pets          — список питомцев
POST   /api/pets          — добавить питомца
GET    /api/owners        — список владельцев
POST   /api/owners        — добавить владельца
GET    /api/owners/:id/pets — питомцы владельца


## Структура

├── gateway/         # API Gateway
├── pets-service/    # Сервис питомцев (MongoDB)
├── owners-service/  # Сервис владельцев (PostgreSQL)
├── CatsAPP_local/   # Локальная сборка
└── docker-compose.yml
