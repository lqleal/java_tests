package aulatestes;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraQuatroOperacoesTest {
	
	@Test
	public void deveSomarCorretamente() {
		CalculadoraQuatroOperacoes c = new CalculadoraQuatroOperacoes();
		assertEquals(2, c.soma(1,1));
	}
	
	@Test
	public void deveSubtrairCorretamente() {
		CalculadoraQuatroOperacoes c = new CalculadoraQuatroOperacoes();
		assertEquals(0, c.subtracao(1,1));
	}
	
	@Test
	public void deveMultiplicarCorretamente() {
		CalculadoraQuatroOperacoes c = new CalculadoraQuatroOperacoes();
		assertEquals(6, c.multiplicacao(3,2));
	}
	
	@Test
	public void deveDividirCorretamente() {
		CalculadoraQuatroOperacoes c = new CalculadoraQuatroOperacoes();
		assertEquals(5, c.divisao(40,8));
	}
	

}
