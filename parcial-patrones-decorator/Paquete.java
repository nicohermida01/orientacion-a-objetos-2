public class Paquete implements PaqueteComponente {
  private String descripcion;
  private String destinatario;
  private String direccionDestino;
  private double valorDeclarado;

  public Paquete(String desc, String dest, String direcDest, double valorDec) {
    this.descripcion = desc;
    this.destinatario = dest;
    this.direccionDestino = direcDest;
    this.valorDeclarado = valorDec;
  }

  public String getDescripcion() {
    return this.descripcion;
  }

  public String getDestinatario() {
    return this.destinatario;
  }

  public String getDireccionDestino() {
    return this.direccionDestino;
  }

  public double getValorDeclarado() {
    return this.valorDeclarado;
  }

  public double getCostoEnvio() {
    return (this.valorDeclarado * 5) / 100
  }
}