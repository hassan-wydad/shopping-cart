package main.java.com.myshop.Utils;

import java.math.BigDecimal;

public record Resultat(BigDecimal sousTotal, BigDecimal taxe, BigDecimal total) { }
