FE 개발 후 `npm run build` 실행 후 생성된 `dist` 하위 파일들을 (`ex. css, js, favicon, index.html` 등을)

spring project의 `src/main/resources/static/`으로 옮겨 줘야 함.

스프링 서버 구동 후 `localhost:8080` 접속 예시 화면
![](./images/image-1.png)

### 주의
>
FE 개발 중에는 port를 `8080`말고 다른 걸로 바꿔줘야 함.
서버 port도 지금 `8080`이라서 변경 안 하면 충돌 발생.  
현재  임의로 `8000`으로 변경해 놓음   `capstone_2024_fe/package.json` 파일에서 `script` 부분 확인
