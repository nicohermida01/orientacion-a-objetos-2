public abstract class ServicioAdicional implements PaqueteComponente {
  private PaqueteComponente paqueteWrapee;

  public ServicioAdicional(PaqueteComponente paquete) {
    this.paqueteWrapee = paquete;
  }

  public String getDescripcion() {
    return this.paqueteWrapee.getDescripcion();
  }

  public String getDestinatario() {
    return this.paqueteWrapee.getDestinatario();
  }

  public String getDireccionDestino() {
    return this.paqueteWrapee.getDireccionDestino();
  }

  public double getValorDeclarado() {
    return this.paqueteWrapee.getValorDeclarado();
  }

  public double getCostoEnvio() {
    return this.paqueteWrapee.getCostoEnvio();
  }
}