# entitlements
🛡️ ABAC Article Platform (Spring Boot + JWT)

A Spring Boot backend demonstrating hybrid RBAC + ABAC authorization using JWT authentication, JSON-based policies, and the Strategy design pattern.

This project focuses on fine-grained, attribute-based authorization rather than simple role checks.

✨ Key Highlights

🔐 JWT-based Authentication (Stateless)

🧠 Attribute-Based Access Control (ABAC)

🧩 Strategy Pattern for Authorization Rules

🏷️ Hybrid RBAC + ABAC

📄 JSON Policy Engine

🛑 Custom 401 / 403 Handling

🧑‍💻 Authorization Model
Roles

USER

SUPER_USER

Attributes Used

username

role

country

🔑 Authorization Rules
Action	Rule
View Articles	Public
Publish Article	USER, SUPER_USER
Comment	USER → same country only
SUPER_USER → any country
Delete Article	Author can delete own article
SUPER_USER → same country only
📜 Sample ABAC Policy (Delete Article)
{
  "anyOf": [
    { "eq": ["user.username", "resource.author"] },
    {
      "allOf": [
        { "eq": ["user.role", "SUPER_USER"] },
        { "eq": ["user.country", "resource.country"] }
      ]
    }
  ]
}

🧠 How Authorization Works
JWT Filter
   ↓
Spring Security (RBAC)
   ↓
Controller
   ↓
ABAC Strategy → Policy Engine


RBAC handles coarse access

ABAC enforces business-specific rules

Policies are evaluated dynamically at runtime

🧩 Design Patterns Used

Strategy Pattern – Separate authorization logic per action

Factory-style Policy Selection

Clean Separation of Concerns

🔐 Tech Stack

Java 17

Spring Boot 3

Spring Security

JWT (jjwt)

Hibernate / JPA

MySQL / PostgreSQL

Lombok

📌 API Examples
🔑 Login
POST /auth/login


Response

{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}

📝 Publish Article
POST /articles
Authorization: Bearer <JWT>

💬 Comment on Article
POST /articles/{id}/comments
Authorization: Bearer <JWT>


Allowed only if ABAC policy evaluates to true

🗑️ Delete Article
DELETE /articles/{id}
Authorization: Bearer <JWT>


Owner OR SUPER_USER (same country)