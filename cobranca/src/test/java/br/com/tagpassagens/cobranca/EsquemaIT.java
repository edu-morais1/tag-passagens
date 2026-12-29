package br.com.tagpassagens.cobranca;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Import(MySqlContainerConfig.class)
@Transactional
class EsquemaIT {

  private static final String INSERIR_USUARIO =
      "INSERT INTO usuario (email, senha_hash, papel) VALUES (?, 'hash', ?)";

  @Autowired private JdbcTemplate jdbc;
  @Autowired private MockMvcTester mvc;

  @Test
  void servicoSobeERespondeQueEstaSaudavel() {
    assertThat(mvc.get().uri("/actuator/health"))
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.status")
        .isEqualTo("UP");
  }

  @Test
  void migracaoCriaATabelaDeUsuarios() {
    jdbc.update(INSERIR_USUARIO, "ana@exemplo.com", "MOTORISTA");

    assertThat(jdbc.queryForObject("SELECT COUNT(*) FROM usuario", Integer.class)).isEqualTo(1);
  }

  @Test
  void bancoRecusaDoisUsuariosComOMesmoEmail() {
    jdbc.update(INSERIR_USUARIO, "ana@exemplo.com", "MOTORISTA");

    assertThatThrownBy(() -> jdbc.update(INSERIR_USUARIO, "ana@exemplo.com", "ANALISTA"))
        .isInstanceOf(DuplicateKeyException.class);
  }

  @Test
  void bancoRecusaPapelDesconhecido() {
    // O Spring não tem exceção própria para CHECK violado no MySQL, por isso o teste olha o nome da regra.
    assertThatThrownBy(() -> jdbc.update(INSERIR_USUARIO, "ana@exemplo.com", "ADMIN"))
        .isInstanceOf(DataAccessException.class)
        .hasMessageContaining("ck_usuario_papel");
  }
}
