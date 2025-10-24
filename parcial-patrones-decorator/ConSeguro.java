public class ConSeguro extends ServicioAdicional {
  public String getDescripcion() {
    return super.getDescripcion() + ' con seguro';
  }

  public double getCostoEnvio() {
    return super.getCostoEnvio() + (super.getValorDeclarado() * 20 / 100);
  }
}