package modelo;

public class Resultado
{
    private final int numeroRuleta;
    private final boolean esRojo;
    private final boolean acierto;
    private final ApuestaBase apuesta;

    public Resultado(int numeroRuleta, ApuestaBase apuesta, boolean esRojo, boolean acierto)
    {
        this.numeroRuleta = numeroRuleta;
        this.apuesta = apuesta;
        this.esRojo = esRojo;
        this.acierto = acierto;
    }

    public int getNumeroRuleta()
    {
        return numeroRuleta;
    }

    public ApuestaBase getTipoApuesta()
    {
        return apuesta;
    }
    public boolean getEsRojo()
    {
        return esRojo;
    }

    public boolean getEsVerde()
    {
        return numeroRuleta == 0;
    }
    public boolean getEsAcierto()
    {
        return acierto;
    }
    public int getMonto()
    {
        return apuesta.getMontoApostado();
    }
}
