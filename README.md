# TP 31 — Microservices Spring Boot, RabbitMQ et MySQL

Ce dépôt contient les deux mini-projets du TP sous forme d'un projet Maven multi-module. Java 17 et Maven sont nécessaires. Le fichier `compose.yaml` démarre RabbitMQ (interface de gestion incluse) et MySQL avec une base `testdb`.



### Captures d'écran — mini-projet 1

**Requête Postman** : `POST http://localhost:8123/publish` avec un corps JSON, réponse `200 OK` « Message Published ».

![Postman - publication du message](docs/screenshots/01-mini1-postman-publish.png)

**Producer** (port 8123) : connexion à RabbitMQ sur `localhost:5673` à la réception de la requête.

![Logs du producer mini1](docs/screenshots/02-mini1-producer-log.png)

**Consumer** (port 8223) : le message JSON est reçu avec son identifiant UUID et sa date.

![Logs du consumer mini1](docs/screenshots/03-mini1-consumer-log.png)

**RabbitMQ** : l'exchange topic `2ite_micro_message_exchange` et la queue `2ite_micro_message_queue` sont créés.

![RabbitMQ - exchanges](docs/screenshots/04-mini1-rabbitmq-exchanges.png)

![RabbitMQ - queues](docs/screenshots/05-mini1-rabbitmq-queues.png)

## Mini-projet 2 — message JSON puis persistance MySQL

Dans deux autres terminaux PowerShell, placez-vous également dans la racine `tp31` avant de lancer Maven (`cd ..` si vous êtes dans un module) :

```powershell
cd C:\Users\rayan\Documents\Codex\2026-12-19\mliaedu-tableau-de-bord-mes-cours\work\tp31
mvn -pl mini2-consumer -am spring-boot:run
```

```powershell
cd C:\Users\rayan\Documents\Codex\2026-12-19\mliaedu-tableau-de-bord-mes-cours\work\tp31
mvn -pl mini2-producer -am spring-boot:run
```

Le consumer déclare l'exchange direct durable `user.exchange`, la queue durable `user.queue` et le binding `user.routingkey`. Il convertit le JSON reçu en entité puis l'enregistre en base. Le schéma et la table `users` sont créés/ajustés par Hibernate.

```powershell
Invoke-RestMethod -Method Post -Uri http://localhost:8081/api/produce -ContentType 'application/json' -Body '{"userId":"1","userName":"Rayan"}'
```

Répéter avec des données différentes. Le consumer journalise chaque ligne créée. Pour consulter MySQL :

```powershell
docker exec -it tp31-mysql mysql -uroot -proot -D testdb -e 'SELECT id, user_id, user_name FROM users;'
```

### Captures d'écran — mini-projet 2

**Requête Postman** : `POST http://localhost:8081/api/produce` avec `userId` et `userName`, réponse `200 OK`.

![Postman - envoi d'un utilisateur](docs/screenshots/06-mini2-postman-produce.png)

**Producer** (port 8081) : publication du message utilisateur vers RabbitMQ.

![Logs du producer mini2](docs/screenshots/07-mini2-producer-log.png)

**Consumer** (port 8082) : connexion MySQL (HikariPool, JPA) puis message reçu et utilisateur persisté en base (`UserEntity`).

![Logs du consumer mini2](docs/screenshots/08-mini2-consumer-log.png)

**RabbitMQ** : la queue `user.queue` et l'exchange direct `user.exchange` apparaissent.

![RabbitMQ - queues](docs/screenshots/09-mini2-rabbitmq-queues.png)

![RabbitMQ - exchanges](docs/screenshots/10-mini2-rabbitmq-exchanges.png)

## Arrêt

Arrêter les applications avec `Ctrl+C`, puis les conteneurs avec :

```powershell
docker compose down
```

Les données MySQL restent dans le volume Docker `tp31-mysql-data`. Pour réinitialiser explicitement les données du TP, utiliser `docker compose down -v`.

## Arborescence

- `mini1-producer` : API REST sur 8123 et publication de messages enrichis en JSON.
- `mini1-consumer` : listener sur 8223 et affichage console.
- `mini2-producer` : API REST sur 8081 et publication d'un utilisateur.
- `mini2-consumer` : listener et persistance JPA dans MySQL.

Chaque consumer déclare la topologie RabbitMQ nécessaire; on peut donc lancer chaque mini-projet séparément. Ne lancez pas les deux mini-projets simultanément avec la même instance RabbitMQ si vous souhaitez garder les vérifications isolées.
