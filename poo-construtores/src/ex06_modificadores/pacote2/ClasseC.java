package ex06_modificadores.pacote2;

import ex06_modificadores.pacote1.ClasseA;

/**
 * SUBCLASSE de ClasseA em OUTRO pacote.
 */
public class ClasseC extends ClasseA {

    public void mostrar() {
        // privado -> ERRO: private
        // padrao  -> ERRO: outro pacote
        System.out.println("ClasseC (subclasse, outro pacote): "
                + protegido + ", " + publico);
    }
}
