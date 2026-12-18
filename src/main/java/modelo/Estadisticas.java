package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Estadisticas {

	private final int totalJugadas;
	private final int victorias;
	private final double porcentajeVictorias;
	private final int rachaMaxima;
	private final String tipoMasJugado;

	public Estadisticas(List<Resultado> resultados) {
		this.totalJugadas = resultados.size();
		this.victorias = contarVictorias(resultados);
		this.porcentajeVictorias = calcularPorcentajeVictorias();
		this.rachaMaxima = calcularRachaMaxima(resultados);
		this.tipoMasJugado = calcularTipoMasJugado(resultados);
	}

	public int getTotalJugadas()
	{
		return this.totalJugadas;
	}

	public int getVictorias()
	{
		return this.victorias;
	}

	public double getPorcentajeVictorias()
	{
		return this.porcentajeVictorias;
	}

	public int getRachaMaxima()
	{
		return this.rachaMaxima;
	}

	public String getTipoMasJugado()
	{
		return this.tipoMasJugado;
	}

	private int contarVictorias(List<Resultado> resultados)
	{
		int contador = 0;
		for (Resultado resultado : resultados)
		{
			if (resultado.getEsAcierto())
			{
				contador++;
			}
		}
		return contador;
	}

	private double calcularPorcentajeVictorias()
	{
		if (totalJugadas == 0)
		{
			return 0.0;
		}
		return (victorias * 100.0) / totalJugadas;
	}

	private int calcularRachaMaxima(List<Resultado> resultados)
	{
		int rachaActual = 0;
		int mejorRacha = 0;
		for (Resultado resultado : resultados)
		{
			if (resultado.getEsAcierto())
			{
				rachaActual++;
				if (rachaActual > mejorRacha)
				{
					mejorRacha = rachaActual;
				}
			}
			else
			{
				rachaActual = 0;
			}
		}
		return mejorRacha;
	}

	private String calcularTipoMasJugado(List<Resultado> resultados)
	{
		if (resultados.isEmpty())
		{
			return null;
		}
		List<String> etiquetasApuestas = new ArrayList<>();
		for (Resultado resultado : resultados)
		{
			etiquetasApuestas.add(resultado.getTipoApuesta().getEtiquetaApuesta());

			// A pesar de que ya no funciona con enum, dejo este comentario para fines personales
			// funciona haciendo [0,0,0,0], donde cada valor es la cantidad de cada enum
			// Por ejemplo, si se apuesta un rojo, y despues un par, quedaria algo como [1,0,1,0]
		}
		String etiquetaMasJugada = "";
		int ValorMayorConteo = 0;

		for (String etiqueta : etiquetasApuestas)
		{
			int conteoPorTipo = Collections.frequency(etiquetasApuestas, etiqueta);
			if (conteoPorTipo > ValorMayorConteo)
			{
				ValorMayorConteo = conteoPorTipo;
				etiquetaMasJugada = etiqueta;
			}
		}
		return etiquetaMasJugada;
	}
}