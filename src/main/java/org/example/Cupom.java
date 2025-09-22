package org.example;

import java.time.LocalDate;

public class Cupom {
    int percentual;
    double teto;
    LocalDate expira;

    Cupom(int percentual, double teto, LocalDate expira) {
        this.percentual = percentual;
        this.teto = teto;
        this.expira = expira;
    }

    boolean isValido() {
        return LocalDate.now().isBefore(expira);
    }

    double aplicarDesconto(double valor) {
        if (!isValido()) return 0;
        double desconto = valor * percentual / 100.0;
        return Math.min(desconto, teto);
    }
}
