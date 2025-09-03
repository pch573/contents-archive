import axios from 'axios';

// axios 인스턴스 생성
const apiClient = axios.create({
    baseURL: 'http://localhost:8080', // 우리 백엔드 서버의 기본 주소
    headers: {
        'Content-Type': 'application/json',
    },
});

export default apiClient;
