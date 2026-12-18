package modelo;

public class ApuestaPar extends ApuestaBase
{
    public ApuestaPar(int montoApostado)
    {
        super(montoApostado,"Paridad: Par");
    }
    @Override
    public boolean acierta(int numero, String color)
    {
        return numero%2==0 && numero!=0;
    }
}
