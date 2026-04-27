package sportCenterSolutions;

public class Cancha {
	private String codigo;
    private String tipo;
    private String ubicacion;
    private Double costoHora;
    private boolean disponible;

    public Cancha(String codigo, String tipo, String ubicacion, Double costoHora) {
        this.codigo = codigo;
        this.tipo = tipo;
        this.ubicacion = ubicacion;
        this.costoHora = costoHora;
        this.disponible = true;
    }

    public void reservar() { this.disponible = false; }
    public void liberar() { this.disponible = true; }

    
    public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getUbicacion() {
		return ubicacion;
	}

	public void setUbicacion(String ubicacion) {
		this.ubicacion = ubicacion;
	}

	public Double getCostoHora() {
		return costoHora;
	}

	public void setCostoHora(Double costoHora) {
		this.costoHora = costoHora;
	}

	public boolean isDisponible() {
		return disponible;
	}

	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}

	@Override
	public String toString() {
	    String estado = disponible ? "Disponible" : "RESERVADA";
	    return "Cancha: " + codigo + " [" + estado + "] | Ubicación: " + ubicacion + " | Tipo: " + tipo + " | Precio: $" + costoHora;
	}
}
