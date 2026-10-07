package org.example.exception;

import java.sql.SQLException;

public class ErroNoBancoException extends SQLException {
    public ErroNoBancoException()
    {
        super("Erro no acesso ao banco");
    }

    public ErroNoBancoException(String message)
    {
        super(message);
    }
}
