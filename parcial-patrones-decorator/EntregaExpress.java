public class EntregaExpress extends ServicioAdicional {
  public String getDescripcion() {
    return super.getDescripcion() + ' entrega express';
  }

  public double getCostoEnvio() {
    return super.getCostoEnvio() + (super.getValorDeclarado() * 50 / 100);
  }
}