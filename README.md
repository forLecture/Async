# Spring Async Demo

Spring Boot에서 `@Async`를 활용한 비동기 처리 예제 프로젝트

## 주요 기능

- `@EnableAsync` 설정을 통한 비동기 처리 활성화
- 비동기 메서드 호출 예제
- ThreadPool 설정 및 관리

## 기술 스택

- Java 17
- Spring Boot 3.x
- Gradle

## 실행 방법

```bash
./gradlew bootRun
```

## 프로젝트 구조

```
src/main/java/dev/be/async/
├── AsyncApplication.java
├── config/
│   ├── AppConfig.java
│   └── AsyncConfig.java
├── controller/
│   └── AsyncController.java
└── service/
    ├── AsyncService.java
    └── EmailService.java
```
