package ex06_modificadores.pacote2;

import ex06_modificadores.pacote1.ClasseA;

/**
 * Classe em OUTRO pacote que NÃO é subclasse de ClasseA.
 */
public class ClasseD {

    public void mostrar(ClasseA a) {
        // a.privado   -> ERRO: private
        // a.padrao    -> ERRO: outro pacote
        // a.protegido -> ERRO: outro pacote e não é subclasse
        System.out.println("ClasseD (outro pacote):   " + a.publico);
    }
}
