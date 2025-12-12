public class LigarLuz implements IComando {

    private Luz luz;

    public LigarLuz(Luz luz) {
        this.luz = luz;
    }

    @Override
    public void executar() {
        luz.ligar();
    }

    @Override
    public void cancelar() {
        luz.desligar();
    }
}