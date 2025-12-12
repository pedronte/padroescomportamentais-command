public class DesligarLuz implements IComando {

    private Luz luz;

    public DesligarLuz(Luz luz) {
        this.luz = luz;
    }

    @Override
    public void executar() {
        luz.desligar();
    }

    @Override
    public void cancelar() {
        luz.ligar();
    }
}