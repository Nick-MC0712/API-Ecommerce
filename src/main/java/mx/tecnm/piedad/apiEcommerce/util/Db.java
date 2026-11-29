package mx.tecnm.piedad.apiEcommerce.util;

import java.sql.Types;
import java.util.UUID;

import org.springframework.jdbc.core.SqlParameterValue;

public final class Db {

    private Db() {
    }

    public static UUID uuid(String valor) {
        return UUID.fromString(valor);
    }

    public static UUID uuidONulo(String valor) {
        return (valor == null || valor.isBlank()) ? null : UUID.fromString(valor);
    }

    public static SqlParameterValue enumPg(String valor) {
        return new SqlParameterValue(Types.OTHER, valor);
    }
}
