# Technical Interview Questions - Answers

## 📘 Java Spring Framework

### **Q1: What is Dependency Injection, and why is it important?**

**Answer:**

**Dependency Injection (DI)** is a design pattern where objects receive their dependencies from external sources rather than creating them internally. Spring Framework implements DI through its IoC (Inversion of Control) container.

**Why is it important?**

1. **Loose Coupling**: Classes don't create their dependencies, making them more flexible
2. **Testability**: Easy to inject mock objects for unit testing
3. **Maintainability**: Changes to dependencies don't require changes to dependent classes
4. **Reusability**: Components can be reused across different contexts
5. **Single Responsibility**: Classes focus on their own logic, not on creating dependencies

**Types of DI in Spring:**

- **Constructor Injection** (recommended - ensures immutability)
- **Setter Injection** (optional dependencies)
- **Field Injection** (less recommended - hard to test)

**Example in our project:**

```java
@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authManager;
}
```

---

### **Q2: What's the difference between Spring MVC and Spring Boot?**

**Answer:**

| Aspect                    | Spring MVC                                            | Spring Boot                                                    |
| ------------------------- | ----------------------------------------------------- | -------------------------------------------------------------- |
| **Definition**            | Web framework for building MVC-based web applications | Opinionated framework built on top of Spring to simplify setup |
| **Configuration**         | Requires extensive XML or Java configuration          | Auto-configuration with sensible defaults                      |
| **Setup Time**            | Manual setup (dependencies, config, server)           | Quick start with embedded server                               |
| **Embedded Server**       | Requires external server (Tomcat, Jetty)              | Embedded server included (Tomcat, Jetty, Undertow)             |
| **Dependency Management** | Manual dependency management                          | Starter dependencies (spring-boot-starter-web)                 |
| **Deployment**            | WAR file deployed to external server                  | Standalone JAR with embedded server                            |
| **Use Case**              | Building web layer of Spring applications             | Building complete microservices/applications quickly           |

**Spring MVC:**

- Part of the Spring Framework
- Focuses on the web layer (Model-View-Controller pattern)
- Requires manual configuration of DispatcherServlet, ViewResolver, etc.

**Spring Boot:**

- Built on top of Spring (includes Spring MVC)
- Provides auto-configuration
- Convention over configuration approach
- Production-ready features (Actuator, metrics, health checks)

## 💾 Databases

### **Q3: Compare MongoDB vs. PostgreSQL: data model, queries, scalability**

**Answer:**

| Feature           | MongoDB                          | PostgreSQL                                 |
| ----------------- | -------------------------------- | ------------------------------------------ |
| **Type**          | NoSQL Document Database          | Relational Database (RDBMS)                |
| **Data Model**    | Documents (JSON-like BSON)       | Tables with rows and columns               |
| **Schema**        | Schema-less (flexible)           | Fixed schema (strict)                      |
| **Relationships** | Embedded documents or references | Foreign keys, JOINs                        |
| **Queries**       | JavaScript-like syntax           | SQL (Structured Query Language)            |
| **Transactions**  | Multi-document ACID (4.0+)       | Full ACID compliance                       |
| **Scalability**   | Horizontal scaling (sharding)    | Vertical scaling + read replicas           |
| **Use Case**      | Flexible, rapidly changing data  | Structured data with complex relationships |

---

#### **Scalability:**

**PostgreSQL:**

- **Vertical Scaling**: Increase CPU, RAM, storage (primary method)
- **Read Replicas**: Scale reads horizontally
- **Partitioning**: Table partitioning for large datasets
- **Limitations**: Harder to scale horizontally for writes

**MongoDB:**

- **Horizontal Scaling**: Sharding across multiple servers
- **Replica Sets**: Automatic failover and read scaling
- **Easier to scale out**: Add more nodes to cluster
- **Better for massive datasets**: Designed for distributed systems

### **Q4: When would you choose one over the other?**

**Answer:**

#### **Choose PostgreSQL when:**

✅ **Data has well-defined relationships**

- E-commerce: Users ↔ Orders ↔ Products
- Banking: Accounts ↔ Transactions
- Social networks: Users ↔ Posts ↔ Comments

✅ **ACID compliance is critical**

- Financial transactions
- Inventory management
- Critical business data

✅ **Complex queries and JOINs are needed**

- Reporting and analytics
- Complex aggregations across multiple tables

✅ **Data integrity is paramount**

- Need foreign key constraints
- Need triggers and stored procedures

✅ **Schema is stable and unlikely to change**

- Enterprise applications with fixed data models

**Example use cases:**

- Banking systems
- E-commerce product catalogs
- CRM systems
- ERP applications

---

#### **Choose MongoDB when:**

✅ **Schema is flexible or evolving**

- Rapid prototyping
- Startup MVPs
- Frequently changing requirements

✅ **High write throughput needed**

- Logging systems
- Real-time analytics
- IoT sensor data
- Social media feeds

✅ **Data is hierarchical or nested**

- JSON APIs
- Content management systems
- User profiles with varying attributes

✅ **Horizontal scalability required**

- Massive datasets (petabytes)
- Distributed systems
- Global applications

✅ **Document-oriented data**

- Blog posts with comments
- Product catalogs with varying attributes
- User sessions

**Example use cases:**

- Content Management Systems (CMS)
- Real-time analytics
- IoT applications
- Mobile app backends
- Caching layers

---

#### **Hybrid Approach (Best of Both Worlds):**

**Our Project Example:**

```
PostgreSQL:
- Users (structured, relational)
- Products (catalog with relationships)
- Orders (transactional data)

MongoDB:
- Shopping Carts (frequently updated, session-based)
- User activity logs (high write volume)
- Product reviews (varying attributes)
```

## ☁️ AWS

### **Q5: Compare EC2 and ECS**

**Answer:**

| Feature         | EC2 (Elastic Compute Cloud)          | ECS (Elastic Container Service)   |
| --------------- | ------------------------------------ | --------------------------------- |
| **What it is**  | Virtual servers in the cloud         | Container orchestration service   |
| **Level**       | Infrastructure as a Service (IaaS)   | Container as a Service (CaaS)     |
| **Management**  | You manage OS, updates, patches      | AWS manages infrastructure        |
| **Deployment**  | Deploy applications directly on VMs  | Deploy Docker containers          |
| **Scaling**     | Manual or Auto Scaling Groups        | Task-based auto-scaling           |
| **Use Case**    | Full control over server environment | Microservices, containerized apps |
| **Cost**        | Pay for running instances            | Pay for EC2 + ECS management      |
| **Flexibility** | Total control                        | Opinionated container management  |

---

### **Q6: How would you ensure high availability and fault tolerance?**

**Answer:**

**High Availability (HA):** System remains operational even if components fail
**Fault Tolerance:** System continues operating despite failures

---

## 🐳 Microservices & Kubernetes

### **Q7: Define microservices and their benefits**

**Answer:**

**Microservices** is an architectural style where an application is composed of small, independent services that communicate over well-defined APIs. Each service is:

- Self-contained
- Independently deployable
- Focused on a specific business capability

---

#### **Monolithic vs Microservices:**

**Monolithic Architecture:**

```
┌─────────────────────────────────────┐
│        Single Application           │
│  ┌─────────────────────────────┐   │
│  │  User Module                │   │
│  │  Product Module             │   │
│  │  Cart Module                │   │
│  │  Order Module               │   │
│  │  Payment Module             │   │
│  └─────────────────────────────┘   │
│         Single Database             │
└─────────────────────────────────────┘

Characteristics:
- All modules in one codebase
- Deploy entire application together
- Single database
- Tight coupling
```

**Microservices Architecture:**

```
┌──────────────┐  ┌──────────────┐  ┌──────────────┐
│ User Service │  │Product Service│ │ Cart Service │
│   (Java)     │  │   (Node.js)   │ │  (Python)    │
│  PostgreSQL  │  │  PostgreSQL   │ │   MongoDB    │
└──────┬───────┘  └──────┬────────┘ └──────┬───────┘
       │                 │                 │
       └─────────────────┼─────────────────┘
                         │
                  [API Gateway]
                         │
                    [Frontend]

Characteristics:
- Each service is independent
- Deploy services separately
- Each service has its own database
- Loose coupling via APIs
```

### **Q8: Explain how Kubernetes supports microservices architectures**

**Answer:**

**Kubernetes (K8s)** is an open-source container orchestration platform that automates deployment, scaling, and management of containerized applications.

---

#### **How Kubernetes Supports Microservices:**

**1. Container Orchestration:**

```yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: product-service
spec:
  replicas: 3
  selector:
    matchLabels:
      app: product-service
  template:
    metadata:
      labels:
        app: product-service
    spec:
      containers:
        - name: product-service
          image: myregistry/product-service:v1.0
          ports:
            - containerPort: 8082
          env:
            - name: DATABASE_URL
              value: "postgresql://db:5432/products"
```

**Kubernetes automatically:**

- Starts 3 containers
- Distributes them across nodes
- Restarts failed containers
- Updates containers with zero downtime

---

**2. Service Discovery:**

```yaml
apiVersion: v1
kind: Service
metadata:
  name: product-service
spec:
  selector:
    app: product-service
  ports:
    - port: 8082
      targetPort: 8082
  type: ClusterIP
```

**How it works:**

```java
String url = "http://product-service:8082/api/products/" + productId;
```

---

**3. Load Balancing:**

```
Client Request → Kubernetes Service → Load Balances
                                      ↓
                     ┌────────────────┼────────────────┐
                     ↓                ↓                ↓
              [Pod 1: :8082]   [Pod 2: :8082]   [Pod 3: :8082]

Traffic distributed automatically across healthy pods
```

---

**4. Auto-Scaling:**

**Horizontal Pod Autoscaler (HPA):**

```yaml
apiVersion: autoscaling/v2
kind: HorizontalPodAutoscaler
metadata:
  name: product-service-hpa
spec:
  scaleTargetRef:
    apiVersion: apps/v1
    kind: Deployment
    name: product-service
  minReplicas: 2
  maxReplicas: 10
  metrics:
    - type: Resource
      resource:
        name: cpu
        target:
          type: Utilization
          averageUtilization: 70
```

**How it works:**

```
Normal traffic:  2 pods running
CPU > 70%:       Scale to 4 pods
CPU > 70%:       Scale to 6 pods
CPU < 30%:       Scale down to 3 pods

Automatic, no manual intervention
```

---

**5. Self-Healing:**

**Kubernetes automatically:**

```
Pod crashes      → Restart pod
Node fails       → Move pods to healthy nodes
Health check fails → Stop sending traffic, restart pod
```

**Example - Liveness Probe:**

```yaml
livenessProbe:
  httpGet:
    path: /actuator/health
    port: 8082
  initialDelaySeconds: 30
  periodSeconds: 10
```

---

**6. Configuration Management:**

**ConfigMaps (non-sensitive config):**

```yaml
apiVersion: v1
kind: ConfigMap
metadata:
  name: product-config
data:
  DATABASE_HOST: "postgresql.default.svc.cluster.local"
  LOG_LEVEL: "INFO"
```

**Secrets (sensitive data):**

```yaml
apiVersion: v1
kind: Secret
metadata:
  name: db-secret
type: Opaque
data:
  password: cGFzc3dvcmQxMjM=
```

**Usage in Pod:**

```yaml
containers:
  - name: product-service
    env:
      - name: DATABASE_PASSWORD
        valueFrom:
          secretKeyRef:
            name: db-secret
            key: password
```

---

**7. Rolling Updates (Zero Downtime):**

```yaml
strategy:
  type: RollingUpdate
  rollingUpdate:
    maxUnavailable: 1
    maxSurge: 1
```

**Update process:**

```
Initial state:     [v1.0] [v1.0] [v1.0]
Step 1:           [v1.0] [v1.0] [v1.0] [v2.0]  ← Start new version
Step 2:           [v1.0] [v1.0] [v2.0]         ← Replace one old
Step 3:           [v1.0] [v2.0] [v2.0]
Step 4:           [v2.0] [v2.0] [v2.0]         ← All updated

Always at least 2 pods running
Zero downtime deployment
```

---

**8. Resource Management:**

```yaml
resources:
  requests:
    memory: "512Mi"
    cpu: "500m"
  limits:
    memory: "1Gi"
    cpu: "1000m"
```

**Benefits:**

- Prevents resource starvation
- Efficient node utilization
- Predictable performance

**Comparison:**

| Without Kubernetes          | With Kubernetes                      |
| --------------------------- | ------------------------------------ |
| Manual container management | Automatic orchestration              |
| Custom health checks        | Built-in liveness/readiness probes   |
| Manual scaling              | Auto-scaling                         |
| Complex networking          | Service discovery and load balancing |
| Custom logging              | Centralized logging                  |
| Manual updates              | Rolling updates with rollback        |

- **Microservices**: Independent services, loose coupling, scalable
- **Kubernetes**: Orchestration, service discovery, auto-scaling, self-healing
