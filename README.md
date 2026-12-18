# What we did

Nous avons fait des endpoints pour créer et modifier supprimer des conseillers, clients et comptes banquaires. On ne peut pas créer de client sans conseiller, ni de compte sans client.

Nous avons utilisé l'IA pour l'annotation de limite de caractères à 5, pour générer plus rapidement les dto, pour un petit peu de débug, et pour la génération du README.



# ProxyBanque

API REST Spring Boot (Java 21, Spring Data JPA, H2, MapStruct, Lombok) pour la gestion de conseillers (`Advisor`), de clients (`Client`) et de comptes bancaires (`Account`).

## Lancement de l'application

```bash
./mvnw spring-boot:run
```

Par défaut, l'application démarre sur `http://localhost:8080`.

---

## Récapitulatif des endpoints

| Ressource | Méthode | Endpoint | Description |
| :--- | :--- | :--- | :--- |
| **Advisors** | `POST` | `/advisors` | Créer un conseiller |
| | `GET` | `/advisors/{id}` | Récupérer un conseiller par ID |
| | `PATCH` | `/advisors/{id}` | Mettre à jour un conseiller |
| | `DELETE` | `/advisors/{id}` | Supprimer un conseiller |
| **Clients** | `POST` | `/clients` | Créer un client rattaché à un conseiller |
| | `GET` | `/clients/{id}` | Récupérer un client par ID (et ses comptes) |
| | `PATCH` | `/clients/{id}` | Mettre à jour partiellement un client |
| | `DELETE` | `/clients/{id}` | Supprimer un client |
| **Accounts** | `POST` | `/accounts` | Créer un compte rattaché à un client |
| | `GET` | `/accounts/{id}` | Récupérer un compte par ID |
| | `PATCH` | `/accounts/{id}` | Mettre à jour partiellement un compte |
| | `DELETE` | `/accounts/{id}` | Supprimer un compte |
| | `POST` | `/accounts/transfer` | Effectuer un virement entre deux comptes |

---

## Requêtes cURL par endpoint

### 1. Conseillers (`/advisors`)

#### Créer un conseiller — `POST /advisors`

Le DTO `AdvisorCreateDto` ne requiert aucun champ (objet JSON vide).

```bash
curl -X POST http://localhost:8080/advisors \
  -H "Content-Type: application/json" \
  -d '{}'
```

#### Récupérer un conseiller — `GET /advisors/{id}`

Retourne `200 OK` avec le conseiller (et ses clients), ou `404 Not Found`.

```bash
curl -X GET http://localhost:8080/advisors/1
```

#### Mettre à jour un conseiller — `PATCH /advisors/{id}`

Retourne `200 OK` ou `404 Not Found`.

```bash
curl -X PATCH http://localhost:8080/advisors/1 \
  -H "Content-Type: application/json" \
  -d '{}'
```

#### Supprimer un conseiller — `DELETE /advisors/{id}`

Retourne `200 OK`.

```bash
curl -X DELETE http://localhost:8080/advisors/1
```

---

### 2. Clients (`/clients`)

#### Créer un client — `POST /clients`

Champs (`ClientCreateDto`) :
- `firstname` *(obligatoire, non vide)*
- `lastname` *(obligatoire, non vide)*
- `advisorId` *(obligatoire, ID d'un conseiller existant)*
- `address`, `postcode`, `city`, `phone` *(optionnels)*

```bash
curl -X POST http://localhost:8080/clients \
  -H "Content-Type: application/json" \
  -d '{
    "firstname": "Alice",
    "lastname": "Dupont",
    "advisorId": 1,
    "address": "12 rue de la Paix",
    "postcode": "75002",
    "city": "Paris",
    "phone": "0612345678"
  }'
```

#### Récupérer un client — `GET /clients/{id}`

Retourne `200 OK` avec le `ClientDto` (incluant la liste `accounts`), ou `404 Not Found`.

```bash
curl -X GET http://localhost:8080/clients/1
```

#### Mettre à jour partiellement un client — `PATCH /clients/{id}`

Seuls les champs fournis (non nuls) sont modifiés (`firstname`, `lastname`, `address`, `postcode`, `city`, `phone`). Retourne `200 OK` ou `404 Not Found`.

```bash
curl -X PATCH http://localhost:8080/clients/1 \
  -H "Content-Type: application/json" \
  -d '{
    "city": "Lyon",
    "postcode": "69001",
    "phone": "0698765432"
  }'
```

#### Supprimer un client — `DELETE /clients/{id}`

Retourne `200 OK`.

```bash
curl -X DELETE http://localhost:8080/clients/1
```

---

### 3. Comptes (`/accounts`)

#### Créer un compte — `POST /accounts`

Crée le compte et l'ajoute à la liste des comptes du client identifié par `clientId`.

Champs (`AccountCreateDto`) :
- `clientId` *(obligatoire, ID d'un client existant)*
- `accountNumber` *(obligatoire, non vide)*
- `balance` *(solde positif, ex. `1500.0`)*
- `openedAt` *(optionnel, date ISO-8601)*

```bash
curl -X POST http://localhost:8080/accounts \
  -H "Content-Type: application/json" \
  -d '{
    "clientId": 1,
    "accountNumber": "FR7612345678901234567890123",
    "balance": 1500.0,
    "openedAt": "2026-12-18T10:00:00Z"
  }'
```

#### Récupérer un compte — `GET /accounts/{id}`

Retourne `200 OK` avec le `AccountDto`, ou `404 Not Found`.

```bash
curl -X GET http://localhost:8080/accounts/1
```

#### Mettre à jour partiellement un compte — `PATCH /accounts/{id}`

Seuls les champs fournis (non nuls) sont modifiés (`accountNumber`, `balance`, `openedAt`). Retourne `200 OK` ou `404 Not Found`.

```bash
curl -X PATCH http://localhost:8080/accounts/1 \
  -H "Content-Type: application/json" \
  -d '{
    "balance": 2000.0
  }'
```

#### Supprimer un compte — `DELETE /accounts/{id}`

Retourne `200 OK`.

```bash
curl -X DELETE http://localhost:8080/accounts/1
```

#### Effectuer un virement — `POST /accounts/transfer`

Transfère `amount` du compte `senderId` vers le compte `receiverId` et retourne le `AccountDto` mis à jour du compte émetteur.

Champs (`AccountTransferDto`) :
- `senderId` *(obligatoire, ID du compte émetteur)*
- `receiverId` *(obligatoire, ID du compte bénéficiaire, différent de `senderId`)*
- `amount` *(obligatoire, strictement positif, inférieur ou égal au solde disponible)*

Erreurs gérées :
- `400 Bad Request` si `senderId == receiverId` ou si le solde de l'émetteur est insuffisant.

```bash
curl -X POST http://localhost:8080/accounts/transfer \
  -H "Content-Type: application/json" \
  -d '{
    "senderId": 1,
    "receiverId": 2,
    "amount": 250.0
  }'
```

---

## Scénario de test complet

Enchaînement dans l'ordre des dépendances (`Advisor` → `Client` → `Accounts` → `Transfer`) :

```bash
# 1. Créer un conseiller (id = 1)
curl -X POST http://localhost:8080/advisors \
  -H "Content-Type: application/json" \
  -d '{}'

# 2. Créer un client rattaché au conseiller 1 (id = 1)
curl -X POST http://localhost:8080/clients \
  -H "Content-Type: application/json" \
  -d '{
    "firstname": "Alice",
    "lastname": "Dupont",
    "advisorId": 1,
    "address": "12 rue de la Paix",
    "postcode": "75002",
    "city": "Paris",
    "phone": "0612345678"
  }'

# 3. Créer deux comptes pour le client 1 (id = 1 et id = 2)
curl -X POST http://localhost:8080/accounts \
  -H "Content-Type: application/json" \
  -d '{
    "clientId": 1,
    "accountNumber": "ACC-0001",
    "balance": 1000.0,
    "openedAt": "2026-12-18T10:00:00Z"
  }'

curl -X POST http://localhost:8080/accounts \
  -H "Content-Type: application/json" \
  -d '{
    "clientId": 1,
    "accountNumber": "ACC-0002",
    "balance": 500.0,
    "openedAt": "2026-12-18T10:00:00Z"
  }'

# 4. Transférer 200.0 du compte 1 vers le compte 2
curl -X POST http://localhost:8080/accounts/transfer \
  -H "Content-Type: application/json" \
  -d '{
    "senderId": 1,
    "receiverId": 2,
    "amount": 200.0
  }'

# 5. Vérifier le client et ses comptes mis à jour
curl -X GET http://localhost:8080/clients/1
```