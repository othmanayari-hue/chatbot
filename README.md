# Assistant de Sante Financiere - alBaraka (MVP)

Application Fullstack MVP pour simuler un chatbot bancaire intelligent pour la Banque alBaraka.

## Stack technique

- **Backend:** Java 21 + Spring Boot
- **Frontend:** Angular
- **Donnees:** Mock data en memoire

## Fonctionnalites

- **Analyse de Budget:** comparaison mois courant vs mois precedent par categorie.
- **Alertes de Solde:** prediction du risque de solde negatif a 7 jours.
- **Round-up:** simulation d'epargne automatique par arrondi a l'euro superieur.

## Charte graphique appliquee (frontend)

- **Primaire (Bordeaux/Rouge):** `#A6192E`
- **Secondaire (Orange):** `#F27A22`
- **Texte (Gris fonce):** `#414042`
- **Fond:** Blanc / Gris tres clair

## Arborescence

```bash
chatbot/
├── backend/
│   ├── pom.xml
│   └── src/main/java/com/albaraka/assistant/
│       ├── api/
│       ├── config/
│       ├── data/
│       ├── dto/
│       ├── models/
│       ├── service/
│       └── FinancialAssistantApplication.java
├── frontend/
│   └── albaraka-assistant/
│       ├── package.json
│       └── src/app/
│           ├── api.service.ts
│           ├── app.ts
│           ├── app.html
│           ├── app.css
│           └── models.ts
├── .gitignore
└── README.md
```

## Lancement backend (Spring Boot)

```bash
cd backend
mvn spring-boot:run
```

API disponible sur `http://localhost:8080`  
Health check: `http://localhost:8080/health`

## Lancement frontend (Angular)

```bash
cd frontend/albaraka-assistant
npm install
npm start
```

Application Angular disponible sur `http://localhost:4200`

## Endpoints REST

- `GET /health`
- `GET /api/user`
- `GET /api/budget-analysis`
- `GET /api/balance-alert`
- `GET /api/round-up`

## Notes architecture

- La logique metier est encapsulee dans `FinancialLogicService`.
- Les donnees mockees sont centralisees dans `MockDataRepository`.
- Les endpoints sont exposes par `FinancialAssistantController`.
- Le frontend Angular consomme l'API via `ApiService`.
