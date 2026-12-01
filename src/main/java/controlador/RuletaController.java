package controlador;

import modelo.*;

public class RuletaController
{
    private static final int SALDO_INICIAL = 1000;
    private final Ruleta ruleta;
    private final SessionController sesion;

    public RuletaController(SessionController sesion, Ruleta ruleta)
    {
        this.ruleta = ruleta;
        this.sesion = sesion;
    }

    private ApuestaBase crearApuesta(String tipo, int monto)
    {
        return switch (tipo)
        {
            case "Rojo" -> new ApuestaRojo(monto);
            case "Negro" -> new ApuestaNegro(monto);
            case "Impar" -> new ApuestaImpar(monto);
            case "Par" -> new ApuestaPar(monto);
            default -> throw new IllegalStateException("Valor desconocido: " + tipo);
        };
    }
    public Resultado realizarApuesta(String tipo, int monto)
    {
        ApuestaBase apuesta = crearApuesta(tipo, monto);
        Resultado resultado = ruleta.apostar(apuesta);
        sesion.getUsuarioActual().agregarResultadoHistorial(resultado); // aqui sesion.getUsuarioActual es como si fuera el usuario en si.
        return resultado;
    }
    public int getSaldo()
    {
        return ruleta.getSaldo();
    }
    public void depositar(int monto)
    {
        ruleta.depositar(monto);
    }

    public void reiniciarSaldo()
    {
        ruleta.reiniciarSaldo();
    }
}
