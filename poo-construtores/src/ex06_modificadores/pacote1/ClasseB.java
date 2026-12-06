package ex06_modificadores.pacote1;

/**
 * Classe no MESMO pacote de ClasseA (não é subclasse).
 */
public class ClasseB {

    public void mostrar(ClasseA a) {
        // a.privado              -> ERRO: private só na própria classe
        System.out.println("ClasseB (mesmo pacote):   "
                + a.padrao + ", " + a.protegido + ", " + a.publico);
    }
}
