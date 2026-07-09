package com.vcsoft.prueba.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import com.vcsoft.prueba.entity.Producto;

public final class ProductoUtil {
    
    private static final String VOCALES = "aeiouáéíóúAEIOUÁÉÍÓÚ";

    private ProductoUtil() {
    }

    public static int contarConsonantes(String texto) {
        if (texto == null || texto.isEmpty()) {
            return 0;
        }

        int contador = 0;
        String textoNormal = texto.toUpperCase();

        for (char c : textoNormal.toCharArray()) {
            boolean esLetra = Character.isLetter(c);
            boolean esVocal = VOCALES.indexOf(c) >= 0;

            if (esLetra && !esVocal) {
                contador++;
            }
        }
        return contador;
    }

    public static Producto productoConMenosConsonantes(List<Producto> productos) {
        if (productos == null || productos.isEmpty()) {
            return null;
        }

        Producto resultado = null;
        int minConsonantes = Integer.MAX_VALUE;

        for(Producto p : productos) {
            int consonantes = contarConsonantes(p.getNombre());
            if (consonantes < minConsonantes) {
                minConsonantes = consonantes;
                resultado = p;
            }
        }
        return resultado;
    }

    public static boolean esPrimo(long numero) {
        if (numero < 2) {
            return false;
        }
        if (numero == 2) {
            return true;
        }
        if (numero % 2 == 0) {
            return false;
        }
        for (long i = 3; i <= numero; i += 2) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static long primoMasCercano(long referencia) {
        if (referencia <= 2) {
            return 2;
        }

        for (long distancia = 0; ; distancia++) {
            long numeroSuperior = referencia + distancia;
            if (esPrimo(numeroSuperior)) {
                return numeroSuperior;
            }

            long numeroInferiror = referencia - distancia;
            if (numeroInferiror >= 2 && esPrimo(numeroInferiror)) {
                return numeroInferiror;
            }
        }
    }

    public static Long primoMasCercanoDePrecioMin(List<Producto> productos) {
        if (productos == null || productos.isEmpty()) {
            return null;
        }
        BigDecimal precioMinimo = productos.stream().map(Producto::getPrecio).min(BigDecimal::compareTo)
                .orElseThrow();

        Long precioRedondeado = precioMinimo.setScale(0, RoundingMode.HALF_UP).longValueExact();
        
        return primoMasCercano(precioRedondeado);
    }

    public static long sumaTotalProductos(List<Producto> productos) {
        return sumaRecursiva(productos, 0);
    }

    private static long sumaRecursiva(List<Producto> productos, int indice) {

        if (productos == null || indice >= productos.size()) {
            return 0;
        }

        long cantidadActual = productos.get(indice).getCantidad() != null ? productos.get(indice).getCantidad() : 0;

        return cantidadActual + sumaRecursiva(productos, indice + 1);
    }
}
