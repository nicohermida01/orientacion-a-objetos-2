public class PaqueteTest {

  @Test
  public void test {
    Paquete paquete = new Paquete('Caja de libros', 'nico', 'mi casa', 20000);

    PaqueteComponente paqueteSeguro = new ConSeguro(paquete);
    PaqueteComponente paqueteSeguroExpress = new EntregaExpress(paqueteSeguro);

    assertsEquals(paqueteSeguroExpress.getCostoEnvio, 15000);
    assertsEquals(paqueteSeguroExpress.getDescripcion, 'Caja de libros con seguro entrega express');
  }
}