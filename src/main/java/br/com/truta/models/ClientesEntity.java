package br.com.truta.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

/**
 * Example JPA entity defined as a Panache Entity.
 * An ID field of Long type is provided, if you want to define your own ID field extends <code>PanacheEntityBase</code> instead.
 *
 * This uses the active record pattern, you can also use the repository pattern instead:
 * {@see https://quarkus.io/guides/hibernate-orm-panache#solution-2-using-the-repository-pattern}.
 *
 * Usage:
 *
 * {@code
 *     public void doSomething() {
 *         MyEntity entity1 = new MyEntity();
 *         entity1.field = "field-1";
 *         entity1.persist();
 *
 *         List<MyEntity> entities = MyEntity.listAll();
 *     }
 * }
 */
@Entity
@Table(name = "CLIENTES")
public class ClientesEntity extends PanacheEntityBase {
    @Id
    @SequenceGenerator(name = "clientes_seq", sequenceName = "clientes_id_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "clientes_seq")
    private Long id;

    @Column(name = "TEXTO_NOME")
    public String nome;
    @Column(name = "CODIGO_CPF")
    public String cpf;
    @Column(name = "TEXTO_EMAIL")
    public String email;
    @Column(name = "NUMERO_VALOR_MENSAL")
    public BigDecimal valorMensal;
    @Column(name = "CODIGO_ATIVO")
    public Boolean ativo;
    @Column(name = "TIMESTAMP_DATA_ADESAO")
    public LocalDateTime dataAdesao;
}

// CREATE TABLE IF NOT EXISTS CLIENTES (
//     ID                          BIGSERIAL       PRIMARY KEY,
//     TEXTO_NOME                  VARCHAR(200)    NOT NULL,
//     CODIGO_CPF                  VARCHAR(11)     NOT NULL UNIQUE,
//     TEXTO_EMAIL                 VARCHAR(200)    NOT NULL,
//     NUMERO_VALOR_MENSAL         DECIMAL(18, 2)  NOT NULL,
//     CODIGO_ATIVO                BOOLEAN         NOT NULL DEFAULT TRUE,
//     TIMESTAMP_DATA_ADESAO       TIMESTAMP       NOT NULL DEFAULT NOW()
// );

