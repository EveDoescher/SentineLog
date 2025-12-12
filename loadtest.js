import http from 'k6/http';
import { check, sleep } from 'k6';

// Configurações do Teste
export const options = {
  stages: [
    { duration: '10s', target: 10 }, // Aquecimento: Sobe para 10 usuários em 10s
    { duration: '30s', target: 50 }, // Carga: Mantém 50 usuários batendo simultaneamente
    { duration: '10s', target: 0 },  // Resfriamento: Desce para 0
  ],
  thresholds: {
    http_req_duration: ['p(95)<500'], // 95% das requisições devem ser mais rápidas que 500ms
    http_req_failed: ['rate<0.01'],   // Menos de 1% de erro permitido
  },
};

export default function () {
  const url = 'http://localhost:8080/api/logs/';

  const payload = JSON.stringify({
    serviceName: "LoadTest-Service",
    environment: "PROD",
    logLevel: "ERROR",
    message: "Teste de carga automatizado k6",
    traceId: "k6-test-id",
    timestamp: new Date().toISOString()
  });

  // Headers
  const params = {
    headers: {
      'Content-Type': 'application/json',
      'x-api-key': 'secret-password-123', // <--- COLOQUE SUA SENHA DO .ENV AQUI
    },
  };

  const res = http.post(url, payload, params);

  // Validação (Check se deu 202 Accepted)
  check(res, {
    'status is 202': (r) => r.status === 202,
  });

  sleep(0.1); // Espera 100ms entre requisições (para não travar seu PC pessoal)
}