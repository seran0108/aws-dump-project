# 1. Node.js 베이스 이미지 설정
FROM node:18

# 2. 작업 디렉토리 설정
WORKDIR /app

# 3. 의존성 파일 복사 및 설치
COPY package*.json ./
RUN npm install

# 4. 소스 코드 복사
COPY . .

# 5. React 개발 서버 포트 오픈 및 실행
EXPOSE 3100
CMD ["npm", "start"]