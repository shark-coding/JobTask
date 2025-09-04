# JobTask

## 🧵 프로젝트 설명
JWT 토큰 인증 방식을 적용한 사용자 **회원가입, 로그인, 로그아웃 기능**을 구현한 백엔드 API 서버 프로젝트입니다. Spring Boot 과제 전형을 위해 제작되었습니다.

백엔드 서버는 stateless 인증을 위한 JWT 발급 및 검증, Redis를 이용한 토큰 관리(블랙리스트) 등의 기능을 담당합니다.


## 📁 프로젝트 구조
`JobTask`는 백엔드와 프론트엔드 프로젝트로 분리되어 있습니다.
```
JobTask/
├── JobTask-backend/      # Spring Boot 백엔드 프로젝트
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/project/jobtask/
│   │   │   │   ├── config        # Spring Security, CORS 등 설정
│   │   │   │   ├── controller    # API 컨트롤러
│   │   │   │   ├── exception     # 예외 처리
│   │   │   │   ├── model         # Entity, DTO, 에러 모델
│   │   │   │   ├── repository    # JPA Repository 인터페이스
│   │   │   │   └── service       # 비즈니스 로직 (회원가입, 로그인, 로그아웃)
│   │   │   └── resources/
│   │   │       ├── application.yaml        # 환경 설정
│   │   │       └── application-secret.yml  # key값
│   │   └── build.gradle.kts
│
├── JobTask-frontend/     # 프론트엔드 프로젝트
│   ├── login.html
│   └── main.html
│
└── README.md
```

## 🧰 기술 스택
**Backend**
- Java 17
- Spring Boot 3.5
- Spring Data JPA
- Spring Security + JWT
- Redis
- PostgreSQL
- Gradle
- Docker

**Frontend**
- HTML / CSS / JavaScript
- Bootstrap 5

## ✨ 주요 기능
**1. 사용자 인증 (Authentication)**
- **회원가입**: 사용자 정보(아이디, 비밀번호, 이름)를 받아 데이터베이스에 저장합니다.
- **로그인**: 아이디와 비밀번호 검증 후, 유효한 사용자에게 **JWT 액세스 토큰**을 발급합니다.
- **로그아웃**: 발급된 JWT 토큰을 **Redis 블랙리스트**에 등록하여 즉시 만료 처리합니다.

**2. JWT 기반 API 보안**
- Spring Security Filter를 통해 모든 API 요청의 JWT 토큰을 검증합니다.
- 로그아웃 처리되어 블랙리스트에 등록된 토큰은 접근을 차단합니다.

**3. 프론트엔드 화면**
- **로그인 페이지**: 사용자가 아이디와 비밀번호를 입력할 수 있는 UI를 제공합니다.
- **메인 페이지**: 로그인 성공 후 진입하는 페이지로, 사용자 이름과 로그아웃 기능을 제공합니다.


## 📑 API 엔드포인트
- `POST /api/v1/users` : 회원가입
- `POST /api/v1/users/authenticate` : 로그인 (JWT 발급)
- `POST /api/v1/users/logout` : 로그아웃 (JWT 무효화)