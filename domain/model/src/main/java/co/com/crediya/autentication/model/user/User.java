package co.com.crediya.autentication.model.user;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class User {
    private UUID userId;
    private String firstName;
    private String lastName;
    private String email;
    private String identityDocument;
    private String phone;
    private BigDecimal baseSalary;
    private String roleId;
}
