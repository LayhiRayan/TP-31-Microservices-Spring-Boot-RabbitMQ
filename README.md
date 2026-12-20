# TP 31 — Microservices Spring Boot, RabbitMQ et MySQL

Ce dépôt contient les deux mini-projets du TP sous forme d'un projet Maven multi-module. Java 17 et Maven sont nécessaires. Le fichier `compose.yaml` démarre RabbitMQ (interface de gestion incluse) et MySQL avec une base `testdb`.

**Important sous Windows :** utilisez un JDK 17 (ou 21) pour Maven. Dans IntelliJ, sélectionnez-le dans **File > Project Structure > Project SDK**, puis dans **Settings > Build, Execution, Deployment > Build Tools > Maven > Runner > JRE**. Vérifiez dans le terminal avec `mvn -version` : la ligne Java doit afficher 17 ou supérieur. Java 8 ne peut pas exécuter Spring Boot 3.

## Démarrer les dépendances

Depuis ce dossier :

```powershell
docker compose up -d
docker compose ps
```

RabbitMQ : interface http://localhost:15672 (identifiants locaux `guest` / `guest`), AMQP sur `5672`. MySQL est sur `3306`, base `testdb`, utilisateur `root`, mot de passe `root`. Ces identifiants sont destinés à l'environnement local du TP.

## Mini-projet 1 — message JSON

Dans deux terminaux PowerShell, commencez par revenir à la racine `tp31` (si vous êtes dans `mini1-consumer`, `cd ..`) :

```powershell
cd C:\Users\rayan\Documents\Codex\2026-12-19\mliaedu-tableau-de-bord-mes-cours\work\tp31
mvn -pl mini1-consumer -am spring-boot:run
```

```powershell
cd C:\Users\rayan\Documents\Codex\2026-12-19\mliaedu-tableau-de-bord-mes-cours\work\tp31
mvn -pl mini1-producer -am spring-boot:run
```

Le consumer écoute `2ite_micro_message_queue`; Spring déclare l'exchange topic `2ite_micro_message_exchange`, la queue durable et le binding `message_routingKey`. Les applications partagent le même contrat JSON.

```powershell
Invoke-RestMethod -Method Post -Uri http://localhost:8123/publish -ContentType 'application/json' -Body '{"message":"Bonjour depuis le TP 31"}'
```

Réponse attendue : `Message Published`. Le consumer affiche le message avec un identifiant UUID et la date générés par le producer. Vérifier aussi l'exchange, la queue et son binding à `http://localhost:15672`.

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
