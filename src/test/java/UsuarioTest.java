import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UsuarioTest {

    Usuario usuario;
    Luz luz;

    @BeforeEach
    void setUp() {
        usuario = new Usuario();
        luz = new Luz();
    }

    @Test
    void deveLigarLuz() {
        IComando ligar = new LigarLuz(luz);
        usuario.executarComando(ligar);

        assertEquals(true, luz.getLigada());
    }

    @Test
    void deveDesligarLuz() {
        IComando desligar = new DesligarLuz(luz);
        usuario.executarComando(desligar);

        assertEquals(false, luz.getLigada());
    }

    @Test
    void deveCancelarDesligarLuz() {
        IComando ligar = new LigarLuz(luz);
        IComando desligar = new DesligarLuz(luz);

        usuario.executarComando(ligar);
        usuario.executarComando(desligar);

        usuario.desfazerUltimoComando();

        assertEquals(true, luz.getLigada());
    }
}
