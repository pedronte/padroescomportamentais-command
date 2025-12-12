public class Luz {

    private boolean ligada = false;

    public void ligar() {
        if (!ligada) {
            ligada = true;
        }
    }

    public void desligar() {
        if (ligada) {
            ligada = false;
        }
    }

    public boolean getLigada() {
        return ligada;
    }
}