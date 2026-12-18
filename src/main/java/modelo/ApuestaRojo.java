package modelo;

public class ApuestaRojo extends ApuestaBase
{
    public ApuestaRojo(int montoApostado)
    {
        super(montoApostado,"Color: Rojo");
    }
    @Override
    public boolean acierta(int numero, String color)
    {
        return color.equalsIgnoreCase("Rojo");
    }
}
