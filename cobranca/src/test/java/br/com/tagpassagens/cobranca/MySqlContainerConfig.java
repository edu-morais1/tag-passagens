package br.com.tagpassagens.cobranca;

import java.util.Map;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.mysql.MySQLContainer;

/** Sobe um MySQL igual ao de produção para os testes de integração. */
@TestConfiguration(proxyBeanMethods = false)
public class MySqlContainerConfig {

  @Bean
  @ServiceConnection
  MySQLContainer mysql() {
    return new MySQLContainer("mysql:8.4")
        // Dados em memória e sem métricas internas: o banco de teste é descartável e sobe mais rápido.
        .withTmpFs(Map.of("/var/lib/mysql", "rw"))
        .withCommand("--performance-schema=OFF", "--skip-log-bin");
  }
}
