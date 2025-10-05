package br.cefetmg.inf.lab20250929;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DequeCircularTest {

    private DequeCircular<Integer> deque;

    @BeforeEach
    void setup() {
        deque = new DequeCircular<>(5);
    }

    @Test
    void testInserirEObter() {
        deque.inserirNoInicio(10);
        deque.inserirNoFim(20);
        assertEquals(10, deque.obterPrimeiro());
        assertEquals(20, deque.obterUltimo());
        assertEquals(2, deque.tamanho());
    }

    @Test
    void testRemoverPrimeiroEUltimo() {
        deque.inserirNoInicio(5);
        deque.inserirNoFim(15);
        assertEquals(5, deque.removerPrimeiro());
        assertEquals(15, deque.removerUltimo());
        assertTrue(deque.estaVazia());
    }

    @Test
    void testToArray() {
        deque.inserirNoInicio(3);
        deque.inserirNoFim(4);
        deque.inserirNoFim(5);
        Integer[] array = deque.toArray();
        assertArrayEquals(new Integer[]{3, 4, 5}, array);
    }

    @Test
    void testToArrayVaziaLancaExcecao() {
        assertThrows(EmptyDequeException.class, () -> {
            deque.toArray();
        });
    }

    @Test
    void testDequeCheiaLancaExcecao() {
        deque.inserirNoFim(1);
        deque.inserirNoFim(2);
        deque.inserirNoFim(3);
        deque.inserirNoFim(4);
        deque.inserirNoFim(5);
        deque.inserirNoFim(6); 
        assertEquals(5, deque.tamanho());
    }
}
