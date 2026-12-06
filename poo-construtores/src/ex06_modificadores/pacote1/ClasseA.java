package ex06_modificadores.pacote1;

/**
 * Classe com um membro de cada nível de acesso.
 */
public class ClasseA {

    private String privado = "private";      // só na própria classe
    String padrao = "(nada)";                // só no mesmo pacote
    protected String protegido = "protected"; // mesmo pacote + subclasses de outros pacotes
    public String publico = "public";        // todas as classes

    public void mostrarTudo() {
        // Dentro da própria classe, todos são acessíveis
        System.out.println("ClasseA (própria classe): "
                + privado + ", " + padrao + ", " + protegido + ", " + publico);
    }
}
