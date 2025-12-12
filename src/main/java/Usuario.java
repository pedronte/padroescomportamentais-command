import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Usuario {
    private final Stack<IComando> historico = new Stack<>();

    public void executarComando(IComando comando) {
        comando.executar();
        historico.add(comando);
    }

    public void desfazerUltimoComando() {
        if (!historico.isEmpty()) {
            IComando ultimo = historico.pop();
            ultimo.cancelar();
        }
    }
}
