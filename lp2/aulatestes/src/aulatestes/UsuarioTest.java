package aulatestes;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UsuarioTest {
	
	@Test
	public void deveValidarNomeCorretamente() {
		Usuario u = new Usuario("Maria");
		assertTrue(u.nomeValido());
	}
	
	@Test
	public void deveRejeitarNomeVazio() {
		Usuario u = new Usuario("");
		assertFalse(u.nomeValido());
	}
	
	@Test
	public void usuarioNaoDeveSerNulo() {
		Usuario u = new Usuario("");
		assertNotNull(u.nomeValido());
	}

}
