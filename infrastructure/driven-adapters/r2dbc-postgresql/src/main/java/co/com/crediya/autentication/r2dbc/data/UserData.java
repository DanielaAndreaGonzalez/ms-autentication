package co.com.crediya.autentication.r2dbc.data;

import java.math.BigDecimal;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("usuario")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserData {
    @Id
    @Column("id_usuario") private UUID userId;

    @Column("nombre")  private String firstName;
    @Column("apellido") private String lastName;
    @Column("email")    private String email;
    @Column("documento_identidad") private String identityDocument;
    @Column("telefono") private String phone;
    @Column("salario_base") private BigDecimal baseSalary;
    @Column("id_rol")       private String roleId;
}

