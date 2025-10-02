Run the application:

mvn spring-boot:run


H2 console:

http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:demo
User: sa
Password: (leave blank)

API Endpoints
1.Import Users

POST /api/users/import

Fetch users from dummyjson and save to H2 DB.

No authentication needed.

2.Login

POST /auth/login

Body example:

{
"username": "emily.johnson@x.dummyjson.com",
"password": "emilyspass"
}


Response:

{
"token": "<JWT Token>"
}

3.Get Users

GET /api/users?q=<searchText>

Headers: Authorization: Bearer <JWT Token>

Response: Filtered users based on search.

4.Get User by ID

GET /api/users/{id}

Get User by Email

GET /api/users/by-email?email=<email>